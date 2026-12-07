package me.alfie.alfinolib.datapacks;

import me.alfie.alfinolib.datapacks.server.ServerDatapackRegistry;
import net.fabricmc.fabric.api.resource.v1.DataResourceLoader;
import net.minecraft.core.HolderLookup;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * The common DatapackRegistry stored on client and server. Simply stores a DatapackKey and its definition.
 * The definition contains a reference to the DatapackKey and its StreamCodec, used for decoding data on the client.
 * Does not store actual data or datapacks, see ServerDatapackRegistry.
 */
public class DatapackRegistry {

    private static final Map<DatapackKey<?>, DatapackDefinition<?>> DEFINITIONS = new HashMap<>();

    public static <A, B, D extends ModDatapack<A, B>> void register(DatapackDefinition<B> definition, Function<HolderLookup.Provider, D> factory) {
        DatapackDefinition<?> existing = DEFINITIONS.put(definition.key(), definition);

        if(existing != null) {
            throw new IllegalStateException(
                    "Duplicate datapack definition registered for " + definition.key()
            );
        }

        DataResourceLoader.get().registerReloadListener(
                definition.key().id().mc(),
                registryLookup -> ServerDatapackRegistry.register(
                        () -> factory.apply(registryLookup)
                )
        );
    }

    public static void clear() {
        DEFINITIONS.clear();
    }

    @SuppressWarnings("unchecked")
    public static <T> DatapackDefinition<T> get(DatapackKey<T> key) {
        return (DatapackDefinition<T>) DEFINITIONS.get(key);
    }
}
