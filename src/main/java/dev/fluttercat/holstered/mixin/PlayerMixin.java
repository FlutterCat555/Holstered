package dev.fluttercat.holstered.mixin;

import dev.fluttercat.holstered.Holstered;
import dev.fluttercat.holstered.TempInterface;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends Entity implements TempInterface {
	public PlayerMixin(EntityType<?> type, Level level) {
		super(type, level);
	}


	@Unique
	private static final EntityDataAccessor<Boolean> IS_HOLDING_BACKSLOT_ITEM =
			SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);

	@Inject(method = "defineSynchedData", at = @At("TAIL"))
	private void defineBackslotData(SynchedEntityData.Builder builder, CallbackInfo ci) {
		builder.define(IS_HOLDING_BACKSLOT_ITEM, false);
	}

	@Override
	public void holstered$setHoldingBackslotItem(boolean value) {
		this.getEntityData().set(IS_HOLDING_BACKSLOT_ITEM, value);
	}

	@Override
	public boolean holstered$isHoldingBackslotItem() {
		return this.getEntityData().get(IS_HOLDING_BACKSLOT_ITEM);
	}

	@Inject(at = @At("HEAD"), method = "tick")
	private void init(CallbackInfo info) {
//		Holstered.LOGGER.info(String.valueOf(holstered$isHoldingBackslotItem()));
	}
}