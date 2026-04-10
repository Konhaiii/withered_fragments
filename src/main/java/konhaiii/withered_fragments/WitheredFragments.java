package konhaiii.withered_fragments;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WitheredFragments implements ModInitializer {
	public static final String MOD_ID = "withered_fragments";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.initialize();
		LOGGER.info("Withered Fragments: Initialized");
	}
}