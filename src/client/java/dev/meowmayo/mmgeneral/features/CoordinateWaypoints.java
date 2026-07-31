package dev.meowmayo.mmgeneral.features;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.IntSliderSetting;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import dev.meowmayo.mmcore.events.MMChatEvent;
import dev.meowmayo.mmcore.rendering.MayoWorldRenderer;
import dev.meowmayo.mmcore.utils.DelayUtils;
import net.minecraft.ChatFormatting;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CoordinateWaypoints {
    private static ToggleSetting partyWaypoint = (ToggleSetting) GeneralConfig.config.getSetting("Party Chat Coordinate Waypoints");
    private static IntSliderSetting pWaypTime = (IntSliderSetting) GeneralConfig.config.getSetting("Party Chat Coordinate Waypoints Duration");

    static Pattern coordinate = Pattern.compile("^Party > (.+): X: (-?\\d+), Y: (-?\\d+), Z: (-?\\d+).*$", Pattern.CASE_INSENSITIVE);

    public static void init() {
        MMChatEvent.SYSTEM.register(chat -> {
            String message = ChatFormatting.stripFormatting(chat.content().getString());

            if (partyWaypoint.getValue()) {
                Matcher matcher = coordinate.matcher(message);

                if (matcher.matches()) {
                    String name = matcher.group(1);
                    int x = Integer.parseInt(matcher.group(2));
                    int y = Integer.parseInt(matcher.group(3));
                    int z = Integer.parseInt(matcher.group(4));

                    int bId = MayoWorldRenderer.addBox(x+0.5, y+0.5, z+0.5, 1, 0xFF00FFFF, true, true);
                    int tId = MayoWorldRenderer.addText(x+0.5, y+1.5, z+0.5, 0.5f, name);

                    DelayUtils.scheduleTask(() -> {
                        MayoWorldRenderer.removeBox(bId);
                        MayoWorldRenderer.removeText(tId);
                    }, pWaypTime.getValue() * 1000);
                }
            }
        });
    }
}
