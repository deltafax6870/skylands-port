package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.world.entity.Entity;

public class GliderFirstStaminaProcedure {
   public static boolean execute(Entity entity) {
      return entity == null
         ? false
         : ((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).gliding_stamina >= 1.0;
   }
}
