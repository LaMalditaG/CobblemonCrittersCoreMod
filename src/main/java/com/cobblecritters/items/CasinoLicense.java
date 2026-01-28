package com.cobblecritters.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.npc.Villager;

public class CasinoLicense extends Item {
    public CasinoLicense(Properties properties) {
        super(properties);
    }


//    @Override
//    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand){
//        player.sendSystemMessage(Component.literal("Interacted"));
//        return InteractionResultHolder.success(player.getItemInHand(hand));
//    }

//    @Override
//    public InteractionResult interactLivingEntity(ItemStack itemStack, Player player, LivingEntity livingEntity, InteractionHand interactionHand) {
//        if(player.level().isClientSide)
//            return InteractionResult.PASS;
//
//        if(livingEntity instanceof Villager){
//            player.sendSystemMessage(Component.literal("Interacted with villager"));
//        }
//
//
//        player.sendSystemMessage(Component.literal("Interacted with entity"));
//        return super.interactLivingEntity(itemStack, player, livingEntity, interactionHand);
//    }
}
