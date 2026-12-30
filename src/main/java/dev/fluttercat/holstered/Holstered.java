package dev.fluttercat.holstered;

import dev.fluttercat.holstered.payload.EquipBackslotServerboundPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Holstered implements ModInitializer {
	public static final String MOD_ID = "holstered";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final AttachmentType<ItemStack> BACKSLOT_ENTITY_ATTACHMENT = AttachmentRegistry.create(
			Holstered.id("backslot_entity_attachment"),
			builder -> builder
					.initializer(() -> ItemStack.EMPTY) // The default value of the Attachment, if one has not been set.
					.syncWith(
							ItemStack.STREAM_CODEC,  // Dictates how to turn the data into a packet to send to clients.
							AttachmentSyncPredicate.all() // Dictates who to send the data to.
					)
	);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		PayloadTypeRegistry.serverboundPlay().register(EquipBackslotServerboundPayload.TYPE, EquipBackslotServerboundPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(EquipBackslotServerboundPayload.TYPE, (payload, context) -> {
			Player player = context.player();
			ItemStack handItem = player.getItemBySlot(EquipmentSlot.MAINHAND);
//			Holstered.LOGGER.info(String.valueOf(handItem));

			//TODO: crashes on putting empty handitem in backslot
			if(handItem.equals(ItemStack.EMPTY)){
				handItem = new ItemStack(Items.DIAMOND);
			}
			ItemStack backItem = player.getAttachedOrElse(BACKSLOT_ENTITY_ATTACHMENT,ItemStack.EMPTY);
			player.setAttached(BACKSLOT_ENTITY_ATTACHMENT,handItem);
			player.setItemSlot(EquipmentSlot.MAINHAND, backItem);
		});

		LOGGER.info("flutter's very original mod about backslots loaded");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
