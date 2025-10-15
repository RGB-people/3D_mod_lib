package com.RGB_people.threedmodellib;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("threedmodellib")
public class ThreeDModelLib {
    public static final String MODID = "threedmodellib";
    public static final Logger LOGGER = LogManager.getLogger();

    public ThreeDModelLib() {
        LOGGER.info("╔══════════════════════════════════════╗");
        LOGGER.info("║           3D Model Library           ║");
        LOGGER.info("║      Multi-Format Loader v2.0        ║");
        LOGGER.info("╚══════════════════════════════════════╝");
        LOGGER.info("✅ OBJ | ✅ FBX | ✅ MDL | ✅ BBMODEL");
        LOGGER.info("✅ GLTF | ✅ mems | ✅ Advanced Animations");
        LOGGER.info("✅ Action-based animation system ready!");
    }
}
