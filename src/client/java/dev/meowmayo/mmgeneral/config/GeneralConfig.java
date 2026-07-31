package dev.meowmayo.mmgeneral.config;

import dev.meowmayo.mmcore.config.ConfigSettings;
import dev.meowmayo.mmcore.config.HudManager;
import dev.meowmayo.mmcore.config.MeowModule;
import dev.meowmayo.mmcore.config.ModConfig;
import dev.meowmayo.mmcore.config.settings.*;

public class GeneralConfig {
    public static MeowModule mainModule = new MeowModule("General");
    public static ConfigSettings config;
    public static HudManager hud;

    public static ToggleSetting hideDeathMixin;

    public static void init() {
        mainModule.getConfig().register(new ToggleSetting("Storage Command", "Allows the usage of a command to open storage /mmos", "Storage", false));
        mainModule.getConfig().register(new TextSetting("Storage Command Allowed Backpacks", "Backpacks to be opened with command | Separate in order with a comma separated list i.e. \"13,9,18\" - opens in order 13, 9, 18", "Storage", ""));
        mainModule.getConfig().register(new ToggleSetting("Bonzo's Mask Announcement", "Announces in party chat when Bonzo's Mask is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Bonzo's Mask Title", "Shows a title on screen when Bonzo's Mask is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Phoenix Pet Announcement", "Announces in party chat when Phoenix Pet is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Phoenix Pet Title", "Shows a title on screen when Phoenix Pet is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Spirit Mask Announcement", "Announces in party chat when Spirit Mask is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Spirit Mask Title", "Shows a title on screen when Spirit Mask is used", "Invincibility Items", false));
        mainModule.getConfig().register(new ToggleSetting("Compact Pearls", "Automatically gets enough pearls to compact and put in hotbar (requires enchanted pearls in personal compactor)", "Pearls", false));
        mainModule.getConfig().register(new ToggleSetting("Always Sprint", "Makes player always sprint", "Always Sprint", false));
        mainModule.getConfig().register(new ToggleSetting("Ragnarok Buff Message", "Sends a message in party chat when using ragnarok.", "Buff Items", false));
        mainModule.getConfig().register(new ToggleSetting("Ragnarok Buff Title", "Creates a title when ragnarok is used.", "Buff Items", false));
        mainModule.getConfig().register(new ToggleSetting("Etherwarp Helper", "Highlights the block you will etherwarp to", " Etherwarp", false));
        mainModule.getConfig().register(new ToggleSetting("Party Chat Coordinate Waypoints", "Draws a waypoint where coordinates in party chat are.", "Waypoints", false));
        mainModule.getConfig().register(new IntSliderSetting("Party Chat Coordinate Waypoints Duration", "How long to draw waypoints for", "Waypoints", 30, 15, 120));

        hideDeathMixin = new ToggleSetting("Hide Entity Deaths", "Hides Entity Death Animation", "Entities", false);
        mainModule.getConfig().register(hideDeathMixin);

        //        mainModule.getConfig().register(new ToggleSetting("Item Tracker", "Tracks what items enter and leave your inventory", "Storage", false));

        mainModule.getHud().register(new HudElementSetting("Invincibility Titles", "Bonzo Mask Procced!"));
        mainModule.getHud().register(new HudElementSetting("Ragnarock Title", "Gained 1035 Strength from Ragnarock"));
//        mainModule.getHud().register(new HudElementSetting("Item Tracker", "Bone Meal +1\nHyperion -1"));

        ModConfig.register(mainModule);

        mainModule.init();

        config = mainModule.getConfig();
        hud = mainModule.getHud();
    }
}
