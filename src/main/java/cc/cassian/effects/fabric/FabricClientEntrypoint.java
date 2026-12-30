//? fabric {
package cc.cassian.effects.fabric;

import cc.cassian.effects.registry.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
//? if <26.4 {
import cc.cassian.effects.client.FreezingParticle;
import cc.cassian.effects.client.FrostbiteRenderer;
import cc.cassian.effects.client.ModModelLayers;
import cc.cassian.effects.registry.ModParticleTypes;
//?}
//? if >=26 && <26.4 {
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
//?} else if <26 {
/*import cc.cassian.effects.client.LegacySpawnEgg;
import cc.cassian.effects.registry.ModBlocks;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.renderer.rendertype.RenderType;
*///?}

public class FabricClientEntrypoint implements ClientModInitializer {
	@Override
	public void onInitializeClient() {

		//? if >=26 && <26.4 {
		ModModelLayers.createLayerDefinitions().forEach((layer, definition) -> ModelLayerRegistry.registerModelLayer(layer, definition::get));
		EntityRenderers.register(ModEntityTypes.FROSTBITE, FrostbiteRenderer::new);
		EntityRenderers.register(ModEntityTypes.ICE_BALL, ThrownItemRenderer::new);
		ParticleProviderRegistry.getInstance().register(ModParticleTypes.FREEZING, FreezingParticle.Provider::new);
		//?} else if <26 {
		/*ModModelLayers.createLayerDefinitions().forEach((layer, definition) -> EntityModelLayerRegistry.registerModelLayer(layer, definition::get));
		EntityRenderers.register(ModEntityTypes.FROSTBITE, FrostbiteRenderer::new);
		EntityRenderers.register(ModEntityTypes.ICE_BALL, ThrownItemRenderer::new);
		ParticleFactoryRegistry.getInstance().register(ModParticleTypes.FREEZING, FreezingParticle.Provider::new);
		BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(), ModBlocks.BRITTLE_ICE, ModBlocks.FROSTED_GLASS, ModBlocks.FROSTED_GLASS_PANE);
		BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), ModBlocks.ICE_CRYSTAL, ModBlocks.ICICLE);
		LegacySpawnEgg.register();
		*///?}
	}
}
//?}
