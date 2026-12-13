package net.untamed;

import net.minecraft.resources.Identifier;
import net.untamed.init.ConfigInit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UntamedMain {

	public static final String MOD_ID = "untamed";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static void init() {
		ConfigInit.init();
	}

	public static Identifier identifierOf(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
