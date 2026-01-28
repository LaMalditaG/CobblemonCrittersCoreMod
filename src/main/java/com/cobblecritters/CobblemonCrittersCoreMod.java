package com.cobblecritters;


import com.cobblecritters.items.ModItems;
import net.fabricmc.api.ModInitializer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CobblemonCrittersCoreMod implements ModInitializer {
	public static final String MOD_ID = "cobblecritters";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {


		LOGGER.info("Hello Fabric world!");

        ModItems.register();


    }


}