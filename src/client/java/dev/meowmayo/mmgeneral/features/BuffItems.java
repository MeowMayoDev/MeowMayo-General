package dev.meowmayo.mmgeneral.features;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.HudElementSetting;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import dev.meowmayo.mmcore.events.MMChatEvent;
import dev.meowmayo.mmcore.screen.MayoScreenRenderer;
import dev.meowmayo.mmcore.utils.ChatUtils;
import dev.meowmayo.mmcore.utils.DelayUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BuffItems {
    private static ToggleSetting ragMessage = (ToggleSetting) GeneralConfig.config.getSetting("Ragnarok Buff Message");
    private static ToggleSetting ragTitle = (ToggleSetting) GeneralConfig.config.getSetting("Ragnarok Buff Title");

    private static HudElementSetting ragLocation = GeneralConfig.hud.getLocation("Ragnarock Title");

    private static final Pattern digitPattern = Pattern.compile("(\\d+)");

    private static boolean ragCast = false;

    public static void init() {
        MMChatEvent.SYSTEM.register(packet -> {
            if (packet.overlay()) {
                String msg = ChatFormatting.stripFormatting(packet.content().getString());
                if (!ragCast && (ragMessage.getValue() || ragTitle.getValue())) {
                    if (msg.length() >= 7 && msg.regionMatches(true, msg.length() - 7, "casting", 0, 7)) {

                        Minecraft mc = Minecraft.getInstance();

                        if (mc.player == null) return;

                        ItemStack held = mc.player.getMainHandItem();

                        if (held.isEmpty()) return;

                        String itemName = held.getDisplayName().getString();

                        if (itemName.toLowerCase().contains("ragnarock")) {
                            ItemLore display = held.get(DataComponents.LORE);

                            if (display == null || display.lines().isEmpty()) return;
                            int strength = 0;

                            for (Component component : display.lines()) {
                                String line = component.getString();
                                if (line.toLowerCase().contains("strength")) {
                                    Matcher num = digitPattern.matcher(line.replaceAll("§.", ""));
                                    if (num.find()) {
                                        strength = (int) (Integer.parseInt(num.group(1)) * 1.5);
                                        ragCast = true;
                                        DelayUtils.scheduleTask(() -> ragCast = false, 3500);
                                        break;
                                    }
                                }
                            }
                            if (ragTitle.getValue()) {
                                int rId = MayoScreenRenderer.addText("Gained " + strength + " strength from Ragnarock", ragLocation.x, ragLocation.y, ragLocation.scale);
                                DelayUtils.scheduleTask(() -> MayoScreenRenderer.removeText(rId), 1000);
                            }
                            if (ragMessage.getValue()) {
                                ChatUtils.partyChat("Gained " + strength + " strength from Ragnarock");
                            }
                        }
                    }
                }
            }
        });
    }
}
