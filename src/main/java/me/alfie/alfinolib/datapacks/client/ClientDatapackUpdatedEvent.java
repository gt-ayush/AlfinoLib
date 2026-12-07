package me.alfie.alfinolib.datapacks.client;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.player.Player;

/**
 * Event that fires after {@link ClientDatapackManager} has been set.
 * <br><br> This is the first moment where it is safe to access the datapack client-side.
 */
public final class ClientDatapackUpdatedEvent {

    public static final Event<Listener> EVENT = EventFactory.createArrayBacked(
            Listener.class,
            listeners -> event -> {
                for (Listener listener : listeners) {
                    listener.onUpdated(event);
                }
            }
    );

    private final Player player;

    public ClientDatapackUpdatedEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public static void fire(Player player) {
        EVENT.invoker().onUpdated(new ClientDatapackUpdatedEvent(player));
    }

    @FunctionalInterface
    public interface Listener {
        void onUpdated(ClientDatapackUpdatedEvent event);
    }
}

