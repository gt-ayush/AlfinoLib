package me.alfie.alfinolib.networking;

import me.alfie.alfinolib.networking.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * Fabric registration entry point for an AlfinoLib network payload.
 */
public final class NetworkRegisterEvent {

    private NetworkRegisterEvent() {
    }

    public static <P extends NetworkPacket<P>> void register(
            Networking.Side receivingSide,
            CustomPacketPayload.Type<P> type,
            StreamCodec<RegistryFriendlyByteBuf, P> codec
    ) {
        Networking.registerPacket(receivingSide, type, codec);
    }
}
