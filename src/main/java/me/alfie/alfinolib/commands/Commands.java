package me.alfie.alfinolib.commands;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

import java.util.ArrayList;

public class Commands {

    private static final ArrayList<ModCommand> COMMANDS = new ArrayList<>();

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) -> {
            for (ModCommand command : COMMANDS) {
                command.build(dispatcher);
            }
        });
    }

    public static void register(ModCommand command) {
        COMMANDS.add(command);
    }

}
