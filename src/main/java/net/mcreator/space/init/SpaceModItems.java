/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.space.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.mcreator.space.item.MoonsauceItem;
import net.mcreator.space.SpaceMod;

public class SpaceModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, SpaceMod.MODID);
	public static final RegistryObject<Item> MOONSAUCE_BUCKET;
	static {
		MOONSAUCE_BUCKET = REGISTRY.register("moonsauce_bucket", MoonsauceItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}