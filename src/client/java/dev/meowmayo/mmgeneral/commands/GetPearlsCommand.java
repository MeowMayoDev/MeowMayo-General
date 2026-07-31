package dev.meowmayo.mmgeneral.commands;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import dev.meowmayo.mmcore.utils.ChatUtils;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Timer;
import java.util.TimerTask;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class GetPearlsCommand {
    private static ToggleSetting compactPearls = (ToggleSetting) GeneralConfig.config.getSetting("Compact Pearls");

    private static boolean waiting = false;

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        var root = literal("getpearls").executes(ctx -> getPearls());
        var alias1 = literal("gfspearls").executes(ctx -> getPearls());

        dispatcher.register(root);
        dispatcher.register(alias1);
    }

    private static int getPearls() {
        if (waiting) return 0;
        waiting = true;

        final LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            waiting = false;
            return 0;
        }

        int pearls = 0;
        int hBar = 0;

        ItemStack[] inv = player.getInventory().getNonEquipmentItems().toArray(new ItemStack[0]);

        for (int i = 0; i < inv.length; i++) {
            ItemStack stack = inv[i];
            if (stack == null || stack.isEmpty()) continue;

            if (stack.getItem() == Items.ENDER_PEARL) {
                pearls += stack.getCount();
                if (i < 9) {
                    hBar += stack.getCount();
                }
            }
        }

        if ((pearls > 16 || pearls != hBar) && compactPearls.getValue()) {
            ChatUtils.command("gfs ender pearl " + (20 - pearls));
            new Timer().schedule(new TimerTask() {
                @Override
                public void run() {
                    ChatUtils.command("gfs ender pearl 16");
                    waiting = false;
                }
            }, 2000);
        } else if (pearls == 16) {
            waiting = false;
        } else {
            ChatUtils.command("gfs ender pearl " + (16 - pearls));
            waiting = false;
        }
        return 1;
    }
}
