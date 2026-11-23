package cc.cassian.effects;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.util.CommonRegistry;
import cc.cassian.asphodel.util.RegistryUtils;
import cc.cassian.asphodel.events.EventDispatcher;
//? if <26.4
import cc.cassian.effects.backport.FrozenCaves;
import cc.cassian.effects.config.ModConfig;
import cc.cassian.effects.events.CommonEvents;
import cc.cassian.effects.references.ModBlockItemIds;
import cc.cassian.effects.references.ModItemIds;
import cc.cassian.effects.registry.*;
import cc.cassian.effects.util.ModUtil;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmbersAndIcicles {
	public static final String MOD_ID = "embers_and_icicles";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final ModConfig CONFIG = ModConfig.createToml(Platform.INSTANCE.getConfigDir(), "", MOD_ID, ModConfig.class);
	public static final CommonRegistry REGISTRY = RegistryUtils.registrar(MOD_ID);
	public static final EventDispatcher EVENTS = new EventDispatcher(MOD_ID);

	public static void onInitialize() {
		ModSoundEvents.init();
		ModParticleTypes.init();
		ModBlocks.init();
		ModBlockItemIds.init();
		ModEntityTypes.init();
		ModItems.init();
		ModEffects.init();
		ModPotions.init();
		ModFeatures.init();
		ModAttachments.init();
		//? if <26.4
		FrozenCaves.setup();
		CommonEvents.setup();
	}

	public static Identifier of(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
