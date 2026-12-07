package me.alfie.alfinolib.debug;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.debug.datapack.TestDatapack;
import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.NetworkRegisterEvent;
import me.alfie.alfinolib.networking.Networking;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;

public record RequestClientTestPacket() implements NetworkPacket<RequestClientTestPacket> {

    public static final Type<RequestClientTestPacket> TYPE = new Type<>(
            new ResourceId(AlfinoLib.MODID, "request_client_test").mc());
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static final StreamCodec<RegistryFriendlyByteBuf, RequestClientTestPacket> STREAM_CODEC =
            StreamCodec.unit(new RequestClientTestPacket());

    @Override
    public void exec(Player player) {
        String testString = ClientDatapackManager.get(TestDatapack.KEY).testString();
        testString = testString.replace("%s", "client");
        player.sendSystemMessage(Component.literal(testString));
    }

    public static void register() {
        NetworkRegisterEvent.register(Networking.Side.CLIENT, RequestClientTestPacket.TYPE, RequestClientTestPacket.STREAM_CODEC);
    }
}
