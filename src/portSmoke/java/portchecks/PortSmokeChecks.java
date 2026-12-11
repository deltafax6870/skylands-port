package portchecks;

import net.mcreator.flyingstuff.util.ContainerItemHandler;
import net.minecraft.core.Direction;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

/** An opt-in development mod; excluded from the distributed main JAR. */
@Mod("port_smoke")
public final class PortSmokeChecks {
    public PortSmokeChecks() {
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, event -> { inventoryChecks(); resourceChecks(event.getServer()); });
    }

    private static void require(boolean value, String message) {
        if (!value) throw new IllegalStateException("Port inventory check failed: " + message);
    }

    private static void inventoryChecks() {
        SimpleContainer inventory = new SimpleContainer(2);
        ContainerItemHandler handler = new ContainerItemHandler(inventory, null);
        require(handler.insertItem(0, new ItemStack(Items.DIAMOND, 12), true).isEmpty(), "simulated insertion result");
        require(inventory.isEmpty(), "simulation must not mutate inventory");
        require(handler.insertItem(0, new ItemStack(Items.DIAMOND, 12), false).isEmpty(), "insertion remainder");
        require(inventory.getItem(0).getCount() == 12, "inserted count");
        require(handler.insertItem(0, new ItemStack(Items.DIAMOND, 62), false).getCount() == 10, "merge overflow");
        require(inventory.getItem(0).getCount() == 64, "stack capacity");
        require(handler.insertItem(0, new ItemStack(Items.IRON_INGOT, 5), false).getCount() == 5, "different-item rejection");
        require(handler.extractItem(0, 20, true).getCount() == 20 && inventory.getItem(0).getCount() == 64, "simulated extraction");
        require(handler.extractItem(0, 20, false).getCount() == 20 && inventory.getItem(0).getCount() == 44, "extraction accounting");
        handler.setStackInSlot(0, ItemStack.EMPTY);
        require(handler.insertItem(0, new ItemStack(Items.ENDER_PEARL, 64), false).getCount() == 48, "item-specific capacity");
        require(inventory.getItem(0).getCount() == 16, "pearl stack maximum");

        SidedContainer sided = new SidedContainer();
        ContainerItemHandler up = new ContainerItemHandler(sided, Direction.UP);
        ContainerItemHandler down = new ContainerItemHandler(sided, Direction.DOWN);
        require(up.getSlots() == 1, "sided slot mapping");
        require(up.insertItem(0, new ItemStack(Items.DIAMOND, 3), false).isEmpty(), "allowed sided insertion");
        require(sided.getItem(2).getCount() == 3 && sided.getItem(0).isEmpty(), "mapped physical slot");
        require(up.extractItem(0, 1, false).isEmpty(), "restricted extraction");
        require(down.extractItem(0, 1, false).getCount() == 1 && sided.getItem(2).getCount() == 2, "allowed extraction");
        require(up.insertItem(0, new ItemStack(Items.IRON_INGOT), false).getCount() == 1, "sided item rule");
        System.out.println("PORT_SMOKE PASS: inventory simulation, merging, extraction, capacity and sided restrictions");
    }

    private static void resourceChecks(net.minecraft.server.MinecraftServer server) {
        java.util.Set<net.minecraft.resources.Identifier> recipes = new java.util.HashSet<>();
        for (var holder : server.getRecipeManager().getRecipes()) recipes.add(holder.id().identifier());
        var expectedRecipes = expectedResources(server, "recipe");
        var missingRecipes = new java.util.HashSet<>(expectedRecipes);
        missingRecipes.removeAll(recipes);
        require(missingRecipes.isEmpty(), "missing recipes: " + missingRecipes);

        java.util.Set<net.minecraft.resources.Identifier> loot = new java.util.HashSet<>();
        server.reloadableRegistries().lookup().lookupOrThrow(net.minecraft.core.registries.Registries.LOOT_TABLE)
                .listElements().forEach(holder -> loot.add(holder.key().identifier()));
        var expectedLoot = expectedResources(server, "loot_table");
        var missingLoot = new java.util.HashSet<>(expectedLoot);
        missingLoot.removeAll(loot);
        require(missingLoot.isEmpty(), "missing loot tables: " + missingLoot);
        System.out.println("PORT_SMOKE PASS: " + expectedRecipes.size() + " mod recipes and " + expectedLoot.size() + " mod loot tables registered");
    }

    private static java.util.Set<net.minecraft.resources.Identifier> expectedResources(net.minecraft.server.MinecraftServer server, String folder) {
        java.util.Set<net.minecraft.resources.Identifier> result = new java.util.HashSet<>();
        server.getResourceManager().listResources(folder,
                id -> id.getNamespace().equals("flying_stuff") && id.getPath().endsWith(".json"))
                .keySet().forEach(id -> result.add(id.withPath(path -> path.substring(folder.length() + 1, path.length() - 5))));
        return result;
    }

    private static final class SidedContainer extends SimpleContainer implements WorldlyContainer {
        SidedContainer() { super(3); }
        @Override public int[] getSlotsForFace(Direction side) { return new int[] { 2 }; }
        @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) { return stack.is(Items.DIAMOND); }
        @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) { return side == Direction.DOWN; }
    }
}
