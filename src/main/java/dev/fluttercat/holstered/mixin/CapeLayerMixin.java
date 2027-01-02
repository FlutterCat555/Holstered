package dev.fluttercat.holstered.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.fluttercat.holstered.Holstered;
import dev.fluttercat.holstered.TempInterface;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CapeLayer.class)
public class CapeLayerMixin {
    @Inject(at = @At("HEAD"), method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V")
    private void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot, CallbackInfo ci) {
        List<AbstractClientPlayer> playersList = Minecraft.getInstance().level.players();
        for (int i = 0; i < playersList.size(); i++) {
            Player player = playersList.get(i);
            if (state.id == player.getId()) {
                if (!((TempInterface) player).holstered$isHoldingBackslotItem()) {
                    ItemStack attached = player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT);
                    ItemStackRenderState item = new ItemStackRenderState();
                    Minecraft.getInstance().getItemModelResolver().appendItemLayers(//got this method from google, figured out everything else
                            item,
                            attached,
                            ItemDisplayContext.FIXED,
                            player.level(),
                            null,//no idea
                            0//also no idea.
                    );
                    poseStack.pushPose();
                    poseStack.translate(0, 0.3, 0.15);
                    item.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
                    poseStack.popPose();
                }
            }
        }
    }
}