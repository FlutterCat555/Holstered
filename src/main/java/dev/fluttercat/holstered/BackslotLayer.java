package dev.fluttercat.holstered;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.players.NameAndId;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.joml.Matrix4f;

import java.util.List;

@Environment(EnvType.CLIENT)
public class BackslotLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final HumanoidModel<AvatarRenderState> model;
    private final EquipmentAssetManager equipmentAssets;

    public BackslotLayer(final RenderLayerParent<AvatarRenderState, PlayerModel> renderer, final EntityModelSet modelSet, final EquipmentAssetManager equipmentAssets) {
        super(renderer);
        this.model = new PlayerCapeModel(modelSet.bakeLayer(ModelLayers.PLAYER_CAPE));
        this.equipmentAssets = equipmentAssets;
    }

    private boolean hasLayer(final ItemStack itemStack, final EquipmentClientInfo.LayerType layerType) {
        Equippable equippable = (Equippable) itemStack.get(DataComponents.EQUIPPABLE);
        if (equippable != null && equippable.assetId().isPresent()) {
            EquipmentClientInfo equipmentClientInfo = this.equipmentAssets.get(equippable.assetId().get());
            return !equipmentClientInfo.getLayers(layerType).isEmpty();
        } else {
            return false;
        }
    }

    public void submit(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final AvatarRenderState state, final float yRot, final float xRot) {
////        Player player = Minecraft.getInstance().player;
////        NameAndId nameAndId = Minecraft.getInstance().getCurrentServer().players.sample().get(0);
////        Holstered.LOGGER.info(String.valueOf(Minecraft.getInstance().getCurrentServer()));
////        Player player = (Player) Minecraft.getInstance().level.getEntity(nameAndId.id());
//        if (Minecraft.getInstance().level == null) {
//            return;
//        }
//
//        List<AbstractClientPlayer> l = Minecraft.getInstance().level.players();
//
//        for (int i = 0; i < l.toArray().length; i++) {
//            Player player = l.get(i);
//            ItemStack attached;
//            if (player == null) {
//                return;
//            }
//            attached = player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT);
//            if (attached == null) {
//                return;
//            }
//            ItemStackRenderState item = new ItemStackRenderState();
//            Minecraft.getInstance().getItemModelResolver().appendItemLayers(//got this method from google, figured out everything else
//                    item,
//                    attached,
//                    ItemDisplayContext.FIXED,
//                    player.level(),
//                    null,//no idea
//                    0//also no idea.
//            );
//            if (!state.isInvisible && !attached.equals(ItemStack.EMPTY)) {
//
////            poseStack.mulPose(new Matrix4f().rotation(Axis.XP.rotationDegrees(state.capeFlap)));
////            Holstered.LOGGER.info(String.valueOf(state.capeLean2));
////            poseStack.mulPose(new Matrix4f().rotation(Axis.XN.rotationDegrees(state.capeLean2)));
////            if(state.showCape){
////                poseStack.translate(0,0,0.05);
////            }
////            poseStack.translate(0.0F,0.35F,0.17F);
////            if (this.hasLayer(state.chestEquipment, LayerType.HUMANOID)) {
////                poseStack.translate(0.0F, -0.053125F, 0.06875F);
////            }
//                poseStack.pushPose();
////            poseStack.translate(0,-1,-0.15);
////            poseStack.mulPose(new Matrix4f().rotate(Axis.XP.rotationDegrees(state.capeLean/2f)));
//////            poseStack.mulPose(new Matrix4f().rotation(Axis.YN.rotationDegrees(state.capeLean2)));
////            poseStack.translate(0,1,0.15);
//                item.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
//                poseStack.popPose();
//
////            poseStack.pushPose();
////            submitNodeCollector.submitModel(this.model, state, poseStack, RenderTypes.entitySolid(Identifier.withDefaultNamespace("textures/environment/end_sky.png")), lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
////            poseStack.popPose();
//            }
//        }
    }
}
