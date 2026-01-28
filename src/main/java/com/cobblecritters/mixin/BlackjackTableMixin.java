package com.cobblecritters.mixin;


import net.andrespr.casinorocket.block.custom.BlackjackTableBlock;
import net.andrespr.casinorocket.block.custom.ChipTableBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BlackjackTableBlock.class)
public class BlackjackTableMixin {

    @ModifyArg( method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BaseEntityBlock;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static BlockBehaviour.Properties contructor(BlockBehaviour.Properties properties){
        return BlockBehaviour.Properties.of().strength(1.0F, 1.0F);
    }
}
