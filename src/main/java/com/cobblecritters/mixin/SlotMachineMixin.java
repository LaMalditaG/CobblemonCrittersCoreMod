package com.cobblecritters.mixin;

import net.andrespr.casinorocket.block.custom.SlotMachineBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SlotMachineBlock.class)
public class SlotMachineMixin {
    @ModifyArg( method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BaseEntityBlock;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static BlockBehaviour.Properties contructor(BlockBehaviour.Properties properties){
        return BlockBehaviour.Properties.of().strength(2.5F, 5.5F);
    }
}
