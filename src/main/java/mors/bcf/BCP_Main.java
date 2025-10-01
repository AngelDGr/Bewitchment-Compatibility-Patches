package mors.bcf;

import moriyashiine.bewitchment.api.event.BloodSetEvents;
import mors.bcf.config.Config;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BCP_Main implements ModInitializer {
	public static final String MOD_ID = "bcf";

	@Override
	public void onInitialize() {
		Config.init("bcp", "Bewitchment Compatibility Patches", Config.class);

		CommandRegistrationCallback.EVENT.register((dispatcher, access, env) -> {
			dispatcher.register(CommandManager.literal("bcp_reload").executes(context -> {
				Config.init("bcp", "Bewitchment Compatibility Patches", Config.class);

				context.getSource().sendMessage(Text.literal("§2[Bewitchment Compatibility Patches]:§a Config reload complete"));
				return 1;
			} ));
		});


		BloodSetEvents.ON_BLOOD_FILL.register((entity, amount, simulate) -> {
			System.out.println("Filling blood of " + entity.getName().getString() +
					" with " + amount + " (simulate=" + simulate + ")");
		});
	}
}