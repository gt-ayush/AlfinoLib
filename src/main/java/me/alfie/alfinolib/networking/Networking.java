package me.alfie.alfinolib.networking;

import me.alfie.alfinolib.networking.codec.StreamCodec;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

/**
 * Main networking class.
 */
public final class Networking {

    private static final List<Runnable> CLIENT_RECEIVER_REGISTRATIONS = new ArrayList<>();

    public enum Side {
        CLIENT,
        SERVER
    }

    public static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        ClientNetworking.sendToServer(packet);
    }

    public static <P extends NetworkPacket<P>> void sendToClient(ServerPlayer player, P packet) {
        ServerPlayNetworking.send(player, packet);
    }

    static <P extends NetworkPacket<P>> void registerPacket(
            Side receivingSide,
            CustomPacketPayload.Type<P> type,
            StreamCodec<RegistryFriendlyByteBuf, P> codec
    ) {
        switch (receivingSide) {
            case CLIENT -> {
                PayloadTypeRegistry.clientboundPlay().register(type, codec.toMinecraftStreamCodec());
                CLIENT_RECEIVER_REGISTRATIONS.add(() -> ClientNetworking.registerPacket(type));
            }
            case SERVER -> {
                PayloadTypeRegistry.serverboundPlay().register(type, codec.toMinecraftStreamCodec());
                ServerPlayNetworking.registerGlobalReceiver(type, (packet, context) ->
                        context.server().execute(() -> packet.exec(context.player()))
                );
            }
        }
    }

    public static void initClient() {
        for (Runnable registration : CLIENT_RECEIVER_REGISTRATIONS) {
            registration.run();
        }
        CLIENT_RECEIVER_REGISTRATIONS.clear();
    }
}
