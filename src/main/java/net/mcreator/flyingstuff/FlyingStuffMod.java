package net.mcreator.flyingstuff;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.AbstractMap.SimpleEntry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.mcreator.flyingstuff.init.FlyingStuffModBlockEntities;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.mcreator.flyingstuff.init.FlyingStuffModEntities;
import net.mcreator.flyingstuff.init.FlyingStuffModFeatures;
import net.mcreator.flyingstuff.init.FlyingStuffModFluidTypes;
import net.mcreator.flyingstuff.init.FlyingStuffModFluids;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.mcreator.flyingstuff.init.FlyingStuffModMenus;
import net.mcreator.flyingstuff.init.FlyingStuffModMobEffects;
import net.mcreator.flyingstuff.init.FlyingStuffModParticleTypes;
import net.mcreator.flyingstuff.init.FlyingStuffModSounds;
import net.mcreator.flyingstuff.init.FlyingStuffModTabs;
import net.mcreator.flyingstuff.init.FlyingStuffModVillagerProfessions;
import net.mcreator.flyingstuff.item.inventory.SkyLandsStarterGuideInventoryCapability;
import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.mcreator.flyingstuff.network.FreefallMessage;
import net.mcreator.flyingstuff.network.St0ButtonMessage;
import net.mcreator.flyingstuff.network.St1ButtonMessage;
import net.mcreator.flyingstuff.procedures.SetupPlayerAnimationProcedure;
import net.mcreator.flyingstuff.world.features.StructureFeature;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.util.thread.SidedThreadGroups;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities.Item;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent.Post;
import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("flying_stuff")
public class FlyingStuffMod {
   public static final Logger LOGGER = LogManager.getLogger(FlyingStuffMod.class);
   public static final String MODID = "flying_stuff";
   private static final String PROTOCOL_VERSION = "1";
   private static final Collection<SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

   public FlyingStuffMod(IEventBus bus) {
      NeoForge.EVENT_BUS.register(this);
      net.mcreator.flyingstuff.world.biome.SkylandsBiomeSource.REGISTRY.register(bus);
      FlyingStuffModSounds.REGISTRY.register(bus);
      FlyingStuffModBlocks.REGISTRY.register(bus);
      FlyingStuffModBlockEntities.REGISTRY.register(bus);
      FlyingStuffModItems.REGISTRY.register(bus);
      FlyingStuffModEntities.REGISTRY.register(bus);
      FlyingStuffModTabs.REGISTRY.register(bus);
      FlyingStuffModFeatures.REGISTRY.register(bus);
      StructureFeature.REGISTRY.register(bus);
      FlyingStuffModMobEffects.REGISTRY.register(bus);
      FlyingStuffModParticleTypes.REGISTRY.register(bus);
      FlyingStuffModVillagerProfessions.PROFESSIONS.register(bus);
      FlyingStuffModMenus.REGISTRY.register(bus);
      FlyingStuffModFluids.REGISTRY.register(bus);
      FlyingStuffModFluidTypes.REGISTRY.register(bus);
      FlyingStuffModVariables.ATTACHMENT_TYPES.register(bus);
      bus.addListener(RegisterPayloadHandlersEvent.class, FlyingStuffMod::registerPayloads);
      bus.addListener(RegisterCapabilitiesEvent.class, FlyingStuffMod::registerCapabilities);
   }

   public static void queueServerWork(int tick, Runnable action) {
      if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER) {
         workQueue.add(new SimpleEntry<>(action, tick));
      }
   }

   private static void registerPayloads(RegisterPayloadHandlersEvent event) {
      PayloadRegistrar registrar = event.registrar("flying_stuff").versioned("1");
      registrar.playToServer(FreefallMessage.TYPE, FreefallMessage.STREAM_CODEC, FreefallMessage::handle);
      registrar.playToServer(St0ButtonMessage.TYPE, St0ButtonMessage.STREAM_CODEC, St0ButtonMessage::handle);
      registrar.playToServer(St1ButtonMessage.TYPE, St1ButtonMessage.STREAM_CODEC, St1ButtonMessage::handle);
      registrar.playToClient(
         FlyingStuffModVariables.PlayerVariablesSyncMessage.TYPE,
         FlyingStuffModVariables.PlayerVariablesSyncMessage.STREAM_CODEC,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::handle
      );
      registrar.playToClient(
         net.mcreator.flyingstuff.network.PlayerAnimationMessage.TYPE,
         net.mcreator.flyingstuff.network.PlayerAnimationMessage.STREAM_CODEC,
         net.mcreator.flyingstuff.network.PlayerAnimationMessage::handle
      );
   }

   private static void registerCapabilities(RegisterCapabilitiesEvent event) {
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GOLDEN_SKY_LEVEL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_GOLDEN_SKY_LEVEL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GOLDEN_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_GOLDEN_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GLACIATED_SKY_LEVEL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_GLACIATED_SKY_LEVEL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GLACIATED_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_GLACIATED_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.LAVIC_SKY_LVL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_LAVIC_SKY_LVL_1_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.LAVIC_SKY_LVL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_LAVIC_SKY_LVL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.ARID_SKY_LEVEL_0_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_ARID_SKY_LEVEL_0_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.ARID_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.OPEN_ARID_SKY_LEVEL_2_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GOLDEN_REWARD_DISPENCER.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.GLACIATED_REWARD_DISPENSER.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.LAVIC_REWARD_DISPENSER.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.ARID_REWARD_DISPENSER.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(Item.BLOCK, FlyingStuffModBlockEntities.ABYSSAL_DOOR.get(), (be, side) -> new WorldlyContainerWrapper(be, side));
      event.registerBlockEntity(
         Item.BLOCK, FlyingStuffModBlockEntities.WALKABLE_ABYSSAL_DOOR.get(), (be, side) -> new WorldlyContainerWrapper(be, side)
      );
      event.registerBlockEntity(Item.BLOCK, FlyingStuffModBlockEntities.PROTO_CHEST.get(), (be, side) -> new WorldlyContainerWrapper(be, side));
      event.registerItem(
         Item.ITEM,
         (stack, context) -> new ItemStacksResourceHandler(0),
         new ItemLike[]{(ItemLike)FlyingStuffModItems.SKY_LANDS_STARTER_GUIDE.get()}
      );
   }

   @SubscribeEvent
   public void tick(Post event) {
      List<SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
      workQueue.forEach(work -> {
         work.setValue(work.getValue() - 1);
         if (work.getValue() == 0) {
            actions.add((SimpleEntry<Runnable, Integer>)work);
         }
      });
      actions.forEach(e -> e.getKey().run());
      workQueue.removeAll(actions);
   }
}
