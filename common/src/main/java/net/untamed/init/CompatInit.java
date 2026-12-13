package net.untamed.init;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.platform.Services;

public class CompatInit {

    public static final Identifier ENVIRONMENTZ_PACK = UntamedMain.identifierOf("environmentz_compat");
    public static final String ENVIRONMENTZ_PACK_PATH = "resourcepacks/environmentz_compat";

    public static boolean isEnvironmentzLoaded() {
        return Services.PLATFORM.isModLoaded("environmentz");
    }

    public static Component environmentzPackTitle() {
        return Component.translatable("pack.untamed.environmentz_compat");
    }
}
