package com.cobblecritters.items;

import com.cobblecritters.CobblemonCrittersCoreMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final Item CASINO_LICENSE = new CasinoLicense(new Item.Properties());
    public static final Item BANK_LICENSE = new Item(new Item.Properties());
    public static final Item GACHA_LICENSE = new Item(new Item.Properties());

    public static void register(){
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.tryBuild(CobblemonCrittersCoreMod.MOD_ID,"casino_license"),CASINO_LICENSE);

        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.tryBuild(CobblemonCrittersCoreMod.MOD_ID,"bank_license"),BANK_LICENSE);

        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.tryBuild(CobblemonCrittersCoreMod.MOD_ID,"gacha_license"),GACHA_LICENSE);

    }
}
