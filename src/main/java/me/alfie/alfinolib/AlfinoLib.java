package me.alfie.alfinolib;

import me.alfie.alfinolib.commands.Commands;
import me.alfie.alfinolib.datapacks.DatapackRegistry;
import me.alfie.alfinolib.datapacks.Datapacks;
import me.alfie.alfinolib.debug.RequestClientTestPacket;
import me.alfie.alfinolib.datapacks.SyncClientDatapackPacket;
import me.alfie.alfinolib.debug.command.CheckDatapackSyncCommand;
import me.alfie.alfinolib.debug.datapack.TestDatapack;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AlfinoLib implements ModInitializer {

    public static final String MODID = "alfinolib";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    @Override
    public void onInitialize() {
        Datapacks.init();
        Commands.init();

        Commands.register(new CheckDatapackSyncCommand());
        SyncClientDatapackPacket.register();
        RequestClientTestPacket.register();

        DatapackRegistry.register(TestDatapack.DEFINITION, TestDatapack::new);
    }

}
