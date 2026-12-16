package com.example.examplemod.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.entity.vehicle.minecart.NewMinecartBehavior;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NewMinecartBehavior.class)
public abstract class NewMinecartBehaviorMixin {

    @Inject(method = "getMaxSpeed", at = @At("HEAD"), cancellable = true)
    private void restrictEmptyMinecartSpeed(
            ServerLevel level,
            CallbackInfoReturnable<Double> cir
    ) {

        AbstractMinecart minecart = ((MinecartBehaviorAccessor) this).nancycarts$getMinecart();

        //i assume this checks if the minecart has a player
        boolean hasPlayer = minecart.getPassengers()
                .stream()
                .anyMatch(passenger -> passenger instanceof Player);

        // if minecrart has a player inside it do this
        if (!hasPlayer) {
            double normalSpeed = 8.0 *
                    (minecart.isInWater() ? 0.5: 1.0)/20.0;

            cir.setReturnValue((normalSpeed));
        }
    }
}
