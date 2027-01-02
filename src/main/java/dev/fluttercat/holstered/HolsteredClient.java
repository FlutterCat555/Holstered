package dev.fluttercat.holstered;

import com.mojang.blaze3d.platform.InputConstants;
import dev.fluttercat.holstered.payload.EquipBackslotServerboundPayload;
import dev.fluttercat.holstered.payload.HoldBackslotItemServerboundPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix3x2fStack;

public class HolsteredClient implements ClientModInitializer {

    public float totalTickProgress = 0F;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category CATEGORY = KeyMapping.Category.register(
                Holstered.id("backslot")
        );

        KeyMapping equipBackslotKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.holstered.equip_backslot", // The translation key for the key mapping.
                        InputConstants.Type.KEYBOARD, // The type of the keybinding.
                        InputConstants.KEY_X, // The keycode of the key.
                        CATEGORY // The category of the mapping.
                ));
        KeyMapping selectBackslotKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.holstered.select_backslot", // The translation key for the key mapping.
                        InputConstants.Type.KEYBOARD, // The type of the keybinding.
                        InputConstants.KEY_R, // The keycode of the key.
                        CATEGORY // The category of the mapping.
                ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (equipBackslotKey.consumeClick()) {
                if (client.player == null) return;
                //get stuff from client ig.  this could be dupe but idc
//                client.player.sendSystemMessage(Component.literal(String.valueOf(client.player.getMainHandItem().getItem())+" is now in backslot"));
                //send payload
                EquipBackslotServerboundPayload payload = new EquipBackslotServerboundPayload(client.player.getId());//foreshadowing is a literary device
                ClientPlayNetworking.send(payload);
            }
            while (selectBackslotKey.consumeClick()) {
                if (client.player == null) return;
                HoldBackslotItemServerboundPayload payload = new HoldBackslotItemServerboundPayload(client.player.getId());
                ClientPlayNetworking.send(payload);
            }
        });

        HudElementRegistry.attachElementAfter(Identifier.withDefaultNamespace("hotbar"), Holstered.id("backslot"), this.hudLayer());

//        LivingEntityRenderLayerRegistrationCallback.EVENT.register((entityType, entityRenderer, registrationHelper,context) -> {
//            if (entityRenderer instanceof AvatarRenderer<?> avatarEntityRenderer) {
//                //        this.addLayer(new CapeLayer(this, context.getModelSet(), context.getEquipmentAssets()));
//                registrationHelper.register(new BackslotLayer(avatarEntityRenderer, context.getModelSet(),context.getEquipmentAssets()));
//            }
//        });
    }


    // #region hud_layer
    private HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            // #endregion hud_layer

            if (false) {
                return;
            }

            int screenCenter = graphics.guiWidth() / 2;

            //hi future me, look at Hud.class' private void extractItemHotbar(final GuiGraphicsExtractor graphics, final DeltaTracker deltaTracker) {

            Identifier texture = Identifier.withDefaultNamespace("textures/gui/sprites/hud/hotbar_offhand_right.png");
            Identifier selectedTexture = Identifier.withDefaultNamespace("textures/gui/sprites/hud/hotbar_selection.png");

            int slotOffsetX;
            int slotOffsetY;
//            Identifier texture = Holstered.id("icon.png");

            // renderLayer, texture, x, y, u, v, width, height, textureWidth, textureHeight
            Player player = Minecraft.getInstance().player;
            if (player != null && player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT) != null) {
                if (((TempInterface) player).holstered$isHoldingBackslotItem()) {
                    slotOffsetX = screenCenter - 18;
                    slotOffsetY = (int) (0.2 * graphics.guiHeight());
                } else {
                    slotOffsetX = screenCenter + 91;
                    slotOffsetY = 0;
                }
//                Holstered.LOGGER.info(String.valueOf(player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT)));
                if (!player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT).equals(ItemStack.EMPTY)) {
                    graphics.blit(RenderPipelines.GUI_TEXTURED, texture, slotOffsetX, graphics.guiHeight() - 23 - slotOffsetY, 0, 0, 29, 24, 29, 24);
                    Hud hud = new Hud(Minecraft.getInstance());//this is probably bad practice
                    hud.toolHighlightTimer = 20;
                    hud.lastToolHighlight = ItemStack.EMPTY;
                    hud.extractSlot(graphics, slotOffsetX + 10, graphics.guiHeight() - 16 - 3 - slotOffsetY, deltaTracker, player, player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT), 2);
//                    graphics.item(player, player.getAttached(Holstered.BACKSLOT_ENTITY_ATTACHMENT), slotOffsetX + 10, graphics.guiHeight() - 16 - 3 - slotOffsetY, 0);
                    if (((TempInterface) player).holstered$isHoldingBackslotItem()) {
                        graphics.blit(RenderPipelines.GUI_TEXTURED, selectedTexture, slotOffsetX + 6, graphics.guiHeight() - 23 - slotOffsetY, 0, 0, 24, 23, 24, 23);
                    }
                    if (((TempInterface) player).holstered$isHoldingBackslotItem()) {
//                        Hud.HOTBAR_SELECTION_SPRITE = Holstered.id("gui/sprites/hud/nothing");//i hate this but it works..
                        Hud.HOTBAR_SELECTION_SPRITE = Holstered.id("hud/nothing");//yep. still hate it.

                    } else {
                        Hud.HOTBAR_SELECTION_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_selection");//yep. still hate it.
                    }
                }
            }
//          graphics.blitSprite(RenderPipelines.GUI_TEXTURED, texture, screenCenter + 91, graphics.guiHeight() - 23, 29, 24); //actual offhand

        };
    }
    // #endregion hud_layer
}
