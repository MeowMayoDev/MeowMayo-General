package dev.meowmayo.mmgeneral.commands;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.TextSetting;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import dev.meowmayo.mmcore.utils.ChatUtils;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.Arrays;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class StorageCommand {
    private static ToggleSetting storageCommand = (ToggleSetting) GeneralConfig.config.getSetting("Storage Command");
    private static TextSetting allowedBackpacks = (TextSetting) GeneralConfig.config.getSetting("Storage Command Allowed Backpacks");

    private static String prev = "";
    public static boolean[] BPStatus = new boolean[0];
    public static String[] BPs = new String[0];

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        var root = literal("openstorage").executes(ctx -> handleStorage());
        var alias1 = literal("mmos").executes(ctx -> handleStorage());
        var alias2 = literal("mmstorage").executes(ctx -> handleStorage());

        dispatcher.register(root);
        dispatcher.register(alias1);
        dispatcher.register(alias2);
    }

    private static int handleStorage() {
        String allowedBps = allowedBackpacks.getValue();

        if (!storageCommand.getValue()) return 0;

        if (!allowedBps.matches("^(\\d+,)*\\d+$")) {
            BPs = new String[0];
            ChatUtils.system("Invalid Backpack list entered");
            return 0;
        }

        BPs = allowedBps.split(",");

        if (BPs.length != BPStatus.length || !prev.equals(allowedBps)) {
            prev = allowedBps;
            BPStatus = new boolean[BPs.length];
            Arrays.fill(BPStatus, false);
        }

        int status = -1;

        for (int i = 0; i < BPs.length; i++) {
            if (!BPStatus[i]) {
                status = i;
                break;
            }
        }

        if (status == -1) {
            ChatUtils.system("All backpacks are filled");
            return 0;
        }

        ChatUtils.command("bp " + BPs[status]);
        return 1;
    }
}
