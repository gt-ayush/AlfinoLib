package me.alfie.alfinolib.datapacks.server;

import me.alfie.alfinolib.datapacks.DataMap;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.MinecraftServer;

/**
 * Event that fires after {@link ServerDatapackManager} finishes pulling data and has built the {@link DataMap}.
 * <br><br> This is the first moment where it is safe to access the datapack server-side.
 */
public final class ServerDatapackUpdatedEvent {

    public static final Event<Listener> EVENT = EventFactory.createArrayBacked(
            Listener.class,
            listeners -> event -> {
                for (Listener listener : listeners) {
                    listener.onUpdated(event);
                }
            }
    );

    private final MinecraftServer server;

    public ServerDatapackUpdatedEvent(MinecraftServer server) {
        this.server = server;
    }

    public MinecraftServer getServer() {
        return server;
    }

    public static void fire(MinecraftServer server) {
        EVENT.invoker().onUpdated(new ServerDatapackUpdatedEvent(server));
    }

    @FunctionalInterface
    public interface Listener {
        void onUpdated(ServerDatapackUpdatedEvent event);
    }
}
