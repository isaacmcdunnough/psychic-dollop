/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.space.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.space.fluid.MoonsauceFluid;
import net.mcreator.space.SpaceMod;

public class SpaceModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, SpaceMod.MODID);
	public static final RegistryObject<FlowingFluid> MOONSAUCE = REGISTRY.register("moonsauce", MoonsauceFluid.Source::new);
	public static final RegistryObject<FlowingFluid> FLOWING_MOONSAUCE = REGISTRY.register("flowing_moonsauce", MoonsauceFluid.Flowing::new);

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(MOONSAUCE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_MOONSAUCE.get(), RenderType.translucent());
		}
	}
}