package dev.meowmayo.mmgeneral.commands;

import dev.meowmayo.mmcore.utils.ChatUtils;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CoordsCommand {
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        var root = literal("sendcoords").executes(ctx -> sendCoords());
        var alias1 = literal("coords").executes(ctx -> sendCoords());

        dispatcher.register(root);
        dispatcher.register(alias1);
    }

    private static int sendCoords() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return 0;
        }
        Vec3 location = player.position();
        ChatUtils.partyChat("X: " + ((int) location.x) + ", Y: " + ((int) location.y) + ", Z: " + ((int) location.z));
        return 1;
    }
}
