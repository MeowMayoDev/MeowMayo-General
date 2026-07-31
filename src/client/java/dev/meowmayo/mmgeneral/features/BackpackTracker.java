package dev.meowmayo.mmgeneral.features;

import dev.meowmayo.mmgeneral.commands.StorageCommand;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public class BackpackTracker {
    private static boolean inInv = false;
    private static int viewing = -1;
    private static AbstractContainerMenu container = null;
    private static final Pattern bpRegex = Pattern.compile(".*Backpack.*\\(Slot #(\\d+)\\)");

    public static void init() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof AbstractContainerScreen<?> gui)) {
                stopTracking();
                return;
            }

            String name = gui.getTitle().getString();
            Matcher matcher = bpRegex.matcher(name);

            if (!matcher.matches()) {
                stopTracking();
                return;
            }

            int slotNum = Integer.parseInt(matcher.group(1));
            viewing = findBackpackIndex(slotNum);

            if (viewing == -1) {
                stopTracking();
                return;
            }

            inInv = true;
            container = gui.getMenu();
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> { // still using tick events cuz im a monkey who doesnt change things
            if (!inInv || viewing == -1 || container == null) return;
            if (!(client.gui.screen() instanceof AbstractContainerScreen)) {
                stopTracking();
                return;
            }

            int items = 0;
            int totalSlots = container.slots.size();
            int backpackSize = totalSlots - 36;

            for (int i = 0; i < backpackSize; i++) {
                Slot slot = container.getSlot(i);
                if (slot.hasItem()) {
                    items++;
                }
            }

            StorageCommand.BPStatus[viewing] = (items == backpackSize);
        });
    }

    private static void stopTracking() {
        inInv = false;
        viewing = -1;
        container = null;
    }

    private static int findBackpackIndex(int slot) {
        if (StorageCommand.BPs == null) return -1;
        String slotStr = String.valueOf(slot);
        for (int i = 0; i < StorageCommand.BPs.length; i++) {
            if (StorageCommand.BPs[i].equals(slotStr)) return i;
        }
        return -1;
    }
}