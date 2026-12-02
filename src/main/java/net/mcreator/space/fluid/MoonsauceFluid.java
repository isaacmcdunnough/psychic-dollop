package net.mcreator.space.fluid;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.space.init.SpaceModItems;
import net.mcreator.space.init.SpaceModFluids;
import net.mcreator.space.init.SpaceModFluidTypes;
import net.mcreator.space.init.SpaceModBlocks;

public abstract class MoonsauceFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> SpaceModFluidTypes.MOONSAUCE_TYPE.get(), () -> SpaceModFluids.MOONSAUCE.get(), () -> SpaceModFluids.FLOWING_MOONSAUCE.get())
			.explosionResistance(100f).bucket(() -> SpaceModItems.MOONSAUCE_BUCKET.get()).block(() -> (LiquidBlock) SpaceModBlocks.MOONSAUCE.get());

	private MoonsauceFluid() {
		super(PROPERTIES);
	}

	public static class Source extends MoonsauceFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends MoonsauceFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}