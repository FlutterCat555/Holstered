package dev.fluttercat.holstered.payload;

import dev.fluttercat.holstered.Holstered;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

//https://docs.fabricmc.net/develop/networking#sending-a-packet-to-the-server
public record EquipBackslotServerboundPayload(int entityId) implements CustomPacketPayload {
    public static final Identifier EQUIP_BACKSLOT_PAYLOAD_ID = Holstered.id("equip_backslot");
    public static final CustomPacketPayload.Type<EquipBackslotServerboundPayload> TYPE = new CustomPacketPayload.Type<>(EQUIP_BACKSLOT_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, EquipBackslotServerboundPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.INT, EquipBackslotServerboundPayload::entityId, EquipBackslotServerboundPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}