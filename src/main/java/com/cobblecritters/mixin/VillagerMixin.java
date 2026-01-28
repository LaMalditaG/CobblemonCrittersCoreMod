package com.cobblecritters.mixin;

import com.cobblecritters.items.ModItems;
import net.andrespr.casinorocket.villager.ShopsRegistry;
import net.andrespr.casinorocket.villager.VillagerTradeHelper;
import net.andrespr.casinorocket.villager.shops.IShop;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;

import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(Villager.class)
public class VillagerMixin{
    @Shadow
    @Final
    private static Logger LOGGER;


    private static final Map<String, IShop> SHOP_TYPES = ShopsRegistry.all();

    @Inject(at=@At(value = "HEAD"),method="mobInteract",cancellable = true)
    public void mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir){
        Villager thisObject = (Villager) (Object)this;
        if(player.level().isClientSide()) return;
        ItemStack item = player.getItemInHand(hand);

        String shopType = getShopType(item,thisObject);

        if(!shopType.isBlank()){
            setShop(thisObject,shopType);
            cir.setReturnValue(InteractionResult.PASS);
            cir.cancel();
        }
    }

    @Unique
    String getShopType(ItemStack item, Villager villager){
        CompoundTag root = new CompoundTag();
        villager.save(root);
        String profession = root.getCompound("VillagerData").getString("profession");
        if(profession.equals("cobbledollars:cobble_merchant")){
            if(item.is(ModItems.BANK_LICENSE)) return "Banker";
            if(item.is(ModItems.CASINO_LICENSE)) return "Chip Dealer";
            if(item.is(ModItems.GACHA_LICENSE)) return "Mr. Lucky";
        }else if(profession.equals("casinorocket:casino_worker")){
            if(item.is(ModItems.CASINO_LICENSE)) return "Cashier";
        }

        return "";
    }

    @Unique
    void setShop(Villager thisObject,String type){
//        String type = "Banker";
        IShop shop = SHOP_TYPES.get(type);
        if (shop == null) {
            LOGGER.info("incorrect shop definition");
            return;
        }

        VillagerTradeHelper.ShopData data = shop.build();

        CompoundTag root = new CompoundTag();

        thisObject.save(root);

        if (data.shops != null && !data.shops.isEmpty()) {
            root.put("CobbleMerchantShop", data.shops);
        }
        if (data.offersNbt != null && data.offersNbt.contains("Recipes")) {
            root.put("Offers", data.offersNbt);
        }

        root.putInt("casinorocket.CustomSuit",data.suitId);

        thisObject.load(root);
    }
}
