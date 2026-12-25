package pulse.visual;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = "pulsevisual",
    name = "PULSE VISUAL MOD",
    version = "1.0"
)
public class PulseVisualMod {

    public static final String MOD_ID = "pulsevisual";
    public static final String MOD_NAME = "PULSE VISUAL MOD";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("PULSE VISUAL MOD loaded!");
    }
}
