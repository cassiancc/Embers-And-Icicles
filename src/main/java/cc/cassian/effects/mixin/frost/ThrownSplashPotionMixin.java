package cc.cassian.effects.mixin.frost;

import cc.cassian.effects.util.FrostyLogic;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26 {
@Mixin({net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion.class, net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownLingeringPotion.class})
//?} else {
/*@Mixin(net.minecraft.world.entity.projectile.ThrownPotion.class)
*///?}
public abstract class ThrownSplashPotionMixin extends ThrowableItemProjectile {

	public ThrownSplashPotionMixin(EntityType<? extends ThrowableItemProjectile> type, Level level) {
		super(type, level);
	}

	//? if >26 {
	@Inject(method = "onHitAsPotion", at = @At("RETURN"))
	public void freezeBlocks(ServerLevel level, ItemStack potionItem, HitResult hitResult, CallbackInfo ci) {
		FrostyLogic.affectBlocksWithPotion(level, potionItem, hitResult);
	}
	//?} else {
	/*@Inject(method = "onHit", at = @At("HEAD"))
	public void freezeBlocks(HitResult result, CallbackInfo ci) {
		FrostyLogic.affectBlocksWithPotion(level(), getItem(), result);
	}
	*///?}



}