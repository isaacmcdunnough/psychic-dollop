/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.space.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.space.block.MoonsauceBlock;
import net.mcreator.space.SpaceMod;

public class SpaceModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, SpaceMod.MODID);
	public static final RegistryObject<Block> MOONSAUCE;
	static {
		MOONSAUCE = REGISTRY.register("moonsauce", MoonsauceBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}