//? if >26 {
package cc.cassian.effects.compat;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.registry.ModPotions;
import cc.cassian.effects.util.FrostyLogic;
import cc.cassian.rrv.api.ReliableRecipeViewerClientPlugin;
import cc.cassian.rrv.api.recipe.ItemView;
import cc.cassian.rrv.common.builtin.interaction.WorldInteractionClientRecipe;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;

import java.util.List;

public class RRVPlugin implements ReliableRecipeViewerClientPlugin {
	@Override
	public void onIntegrationInitialize() {
		ItemView.addClientRecipeProvider(list -> {
			FrostyLogic.FROSTED.forEach((unfrosted, frosted) -> {
				if (unfrosted.asItem().getDefaultInstance().isEmpty()) return;
				//~ if >=26.4 '(ModPotions.'->'(Potions.'
				list.add(new WorldInteractionClientRecipe(EmbersAndIcicles.of("/frost_" + frosted.asphodel$identifier().getPath()), SlotContent.of(unfrosted), SlotContent.of(List.of(createSplashPotion(ModPotions.FREEZING), createSplashPotion(ModPotions.LONG_FREEZING))), SlotContent.of(frosted)));
				list.add(new WorldInteractionClientRecipe(EmbersAndIcicles.of("/unfrost_" + frosted.asphodel$identifier().getPath()), SlotContent.of(frosted), SlotContent.of(List.of(createSplashPotion(ModPotions.BURNING), createSplashPotion(ModPotions.LONG_BURNING))), SlotContent.of(unfrosted)));
			});
		});
	}

	private static ItemStack createSplashPotion(Holder<Potion> effect) {
		return new ItemStack(Items.SPLASH_POTION.builtInRegistryHolder(), 1, DataComponentPatch.builder().set(DataComponents.POTION_CONTENTS, new PotionContents(effect)).build());
	}
}
//?}