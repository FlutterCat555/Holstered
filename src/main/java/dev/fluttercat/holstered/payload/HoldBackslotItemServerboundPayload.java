package dev.fluttercat.holstered.payload;

import dev.fluttercat.holstered.Holstered;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record HoldBackslotItemServerboundPayload(int entityId) implements CustomPacketPayload {
    public static final Identifier HOLD_BACKSLOT_PAYLOAD_ID = Holstered.id("hold_backslot");
    public static final CustomPacketPayload.Type<HoldBackslotItemServerboundPayload> TYPE = new CustomPacketPayload.Type<>(HOLD_BACKSLOT_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, HoldBackslotItemServerboundPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.INT, HoldBackslotItemServerboundPayload::entityId, HoldBackslotItemServerboundPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
