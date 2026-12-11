package com.serilum.placeableblazerods;


import com.serilum.collective.services.Services;
import com.serilum.placeableblazerods.blocks.BlazeRodBlock;
import com.serilum.placeableblazerods.data.Constants;
import com.serilum.placeableblazerods.util.Reference;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModCommon {

	public static void init() {
		load();
	}

	private static void load() {

	}

	public static void registerAssets(Object modEventBusObject) {
		Services.REGISTERBLOCK.registerBlockWithoutItem(modEventBusObject, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "blaze_rod"), (properties) -> new BlazeRodBlock(properties), BlockBehaviour.Properties.of().strength(0.0F).lightLevel((blockState) -> { return 14; }).sound(BlockSoundSets.WOOD).noOcclusion(), true);
	}

	public static void setAssets() {
		Constants.BLAZE_ROD_BLOCK = (BlazeRodBlock)Services.REGISTERBLOCK.getRegisteredBlockWithoutItem(Identifier.fromNamespaceAndPath(Reference.MOD_ID, "blaze_rod"));
	}
}