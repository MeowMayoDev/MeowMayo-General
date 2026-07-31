package dev.meowmayo.mmgeneral;

import dev.meowmayo.mmgeneral.commands.CoordsCommand;
import dev.meowmayo.mmgeneral.commands.GetPearlsCommand;
import dev.meowmayo.mmgeneral.commands.StorageCommand;
import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmgeneral.features.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public class MeowMayoGeneralClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        GeneralConfig.init();

        BackpackTracker.init();
        BuffItems.init();
        CoordinateWaypoints.init();
        EtherwarpHelper.init();
        InvulnerabilityItems.init();
        ToggleSprint.init();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            StorageCommand.register(dispatcher);
            GetPearlsCommand.register(dispatcher);
            CoordsCommand.register(dispatcher);
        });
	}
}