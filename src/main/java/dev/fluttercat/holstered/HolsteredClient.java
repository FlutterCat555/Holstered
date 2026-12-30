package dev.fluttercat.holstered;

import com.mojang.blaze3d.platform.InputConstants;
import dev.fluttercat.holstered.payload.EquipBackslotServerboundPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;

public class HolsteredClient implements ClientModInitializer {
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

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (equipBackslotKey.consumeClick()) {
                if (client.player == null) return;
                //get stuff from client ig.  this could be dupe but idc
                client.player.sendSystemMessage(Component.literal(String.valueOf(client.player.getMainHandItem().getItem())+" is now in backslot"));
                //send payload
                EquipBackslotServerboundPayload payload = new EquipBackslotServerboundPayload(client.player.getId());//foreshadowing is a literary device
                ClientPlayNetworking.send(payload);
            }
        });
    }
}
