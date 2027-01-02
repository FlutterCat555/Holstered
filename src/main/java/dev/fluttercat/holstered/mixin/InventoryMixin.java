package dev.fluttercat.holstered.mixin;

import dev.fluttercat.holstered.TempInterface;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Inventory.class)
public abstract class InventoryMixin {
	@Shadow
	public abstract void setSelectedSlot(int selected);

	@Unique
	private int lockedSelected;

	@Inject(at = @At("HEAD"), method = "getSelectedSlot")
	private void getSelectedSlot(CallbackInfoReturnable<Integer> cir) {
		if (Minecraft.getInstance().player==null) return;
		if(((TempInterface) Minecraft.getInstance().player).holstered$isHoldingBackslotItem()) {
			setSelectedSlot(lockedSelected);
		}
	}

	@Inject(at = @At("HEAD"), method = "setSelectedSlot")
	private void logSetSelectedSlot(int selected, CallbackInfo ci) {
		if (Minecraft.getInstance().player==null) return;
		if(!((TempInterface) Minecraft.getInstance().player).holstered$isHoldingBackslotItem()) {
			lockedSelected = selected;
		}
	}
}