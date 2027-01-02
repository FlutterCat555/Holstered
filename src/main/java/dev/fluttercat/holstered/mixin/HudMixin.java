package dev.fluttercat.holstered.mixin;

import dev.fluttercat.holstered.Holstered;
import dev.fluttercat.holstered.TempInterface;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class HudMixin {
	@Inject(at = @At("HEAD"), method = "extractSelectedItemName", cancellable = true)
	private void extractSelectedItemName(GuiGraphicsExtractor graphics, CallbackInfo ci) {
//		if (((TempInterface) Minecraft.getInstance().player).holstered$isHoldingBackslotItem()) {
//			ci.cancel();
//		}
	}
}