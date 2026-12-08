//? if <26 {
/*package cc.cassian.effects.compat;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.registry.ModPotions;
import cc.cassian.effects.util.FrostyLogic;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiWorldInteractionRecipe;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;

import java.util.List;

@EmiEntrypoint
public class EMIPlugin implements EmiPlugin {

	@Override
	public void register(EmiRegistry registry) {
		FrostyLogic.FROSTED.forEach((unfrosted, frosted) -> {
			if (unfrosted.asItem().getDefaultInstance().isEmpty()) return;
			registry.addRecipe(EmiWorldInteractionRecipe.builder().id(EmbersAndIcicles.of("/frost_" + frosted.asphodel$identifier().getPath())).leftInput((EmiStack.of(unfrosted))).rightInput(EmiIngredient.of(List.of(createSplashPotion(ModPotions.FREEZING), createSplashPotion(ModPotions.LONG_FREEZING))), false).output(EmiStack.of(frosted)).build());
			registry.addRecipe(EmiWorldInteractionRecipe.builder().id(EmbersAndIcicles.of("/unfrost_" + frosted.asphodel$identifier().getPath())).leftInput((EmiStack.of(frosted))).rightInput(EmiIngredient.of(List.of(createSplashPotion(ModPotions.BURNING), createSplashPotion(ModPotions.LONG_BURNING))), false).output(EmiStack.of(unfrosted)).build());
		});
	}

	private static EmiStack createSplashPotion(Holder<Potion> effect) {
		return EmiStack.of(new ItemStack(Items.SPLASH_POTION.builtInRegistryHolder(), 1, DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(effect)).build()));
	}


}
*///?}