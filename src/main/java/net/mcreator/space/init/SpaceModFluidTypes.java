/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.space.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fluids.FluidType;

import net.mcreator.space.fluid.types.MoonsauceFluidType;
import net.mcreator.space.SpaceMod;

public class SpaceModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, SpaceMod.MODID);
	public static final RegistryObject<FluidType> MOONSAUCE_TYPE = REGISTRY.register("moonsauce", MoonsauceFluidType::new);
}