package net.mcreator.flyingstuff.init;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.mcreator.flyingstuff.FlyingStuffMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(
)
public class FlyingStuffModVillagerProfessions {
   private static final Map<String, FlyingStuffModVillagerProfessions.ProfessionPoiType> POI_TYPES = new HashMap<>();
   public static final DeferredRegister<VillagerProfession> PROFESSIONS = DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, "flying_stuff");
   public static final DeferredHolder<VillagerProfession, VillagerProfession> COOL = registerProfession(
      "cool",
      () -> (Block)FlyingStuffModBlocks.CELESTIUM_ANVIL.get(),
      () -> (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.villager.trade"))
   );

   private static DeferredHolder<VillagerProfession, VillagerProfession> registerProfession(String name, Supplier<Block> block, Supplier<SoundEvent> soundEvent) {
      POI_TYPES.put(name, new FlyingStuffModVillagerProfessions.ProfessionPoiType(block, null));
      return PROFESSIONS.register(
         name,
         () -> {
            Predicate<Holder<PoiType>> poiPredicate = poiTypeHolder -> POI_TYPES.get(name).poiType != null
                  && poiTypeHolder.value() == POI_TYPES.get(name).poiType.value();
            var trades = new it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<net.minecraft.resources.ResourceKey<net.minecraft.world.item.trading.TradeSet>>();
            trades.put(1, ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath("flying_stuff", "cool/level_1")));
            trades.put(2, ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath("flying_stuff", "cool/level_2")));
            return new VillagerProfession(net.minecraft.network.chat.Component.translatable("entity.minecraft.villager.flying_stuff." + name), poiPredicate, poiPredicate, ImmutableSet.of(), ImmutableSet.of(), soundEvent.get(), trades);
         }
      );
   }

   @SubscribeEvent
   public static void registerProfessionPointsOfInterest(RegisterEvent event) {
      event.register(
         Registries.POINT_OF_INTEREST_TYPE,
         registerHelper -> {
            for (Entry<String, FlyingStuffModVillagerProfessions.ProfessionPoiType> entry : POI_TYPES.entrySet()) {
               Block block = entry.getValue().block.get();
               String name = entry.getKey();
               Optional<Holder<PoiType>> existingCheck = PoiTypes.forState(block.defaultBlockState());
               if (existingCheck.isPresent()) {
                  FlyingStuffMod.LOGGER
                     .error("Skipping villager profession " + name + " that uses POI block " + block + " that is already in use by " + existingCheck);
               } else {
                  PoiType poiType = new PoiType(ImmutableSet.copyOf(block.getStateDefinition().getPossibleStates()), 1, 1);
                  registerHelper.register(Identifier.fromNamespaceAndPath("flying_stuff", name), poiType);
                  entry.getValue().poiType = (Holder<PoiType>)BuiltInRegistries.POINT_OF_INTEREST_TYPE
                     .get(ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, Identifier.fromNamespaceAndPath("flying_stuff", name)))
                     .orElseThrow();
               }
            }
         }
      );
   }

   private static class ProfessionPoiType {
      final Supplier<Block> block;
      Holder<PoiType> poiType;

      ProfessionPoiType(Supplier<Block> block, Holder<PoiType> poiType) {
         this.block = block;
         this.poiType = poiType;
      }
   }
}
