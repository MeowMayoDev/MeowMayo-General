package dev.meowmayo.mmgeneral.features;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;

public class ToggleSprint {
    private static ToggleSetting toggleSprintSetting = (ToggleSetting) GeneralConfig.config.getSetting("Always Sprint");

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) return;

            boolean alwaysSprintEnabled = toggleSprintSetting.getValue();
            KeyMapping sprintKey = client.options.keySprint;

            if (alwaysSprintEnabled) {
                if (client.options.toggleSprint().get()) {
                    if (!client.player.isSprinting()) {
                        sprintKey.setDown(true);
                    }
                } else {
                    sprintKey.setDown(true);
                }
            } else {
                sprintKey.setDown(sprintKey.isDown());
            }
        });
    }
}
