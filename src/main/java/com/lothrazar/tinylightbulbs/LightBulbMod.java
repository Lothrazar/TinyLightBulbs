package com.lothrazar.tinylightbulbs;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(LightBulbMod.MODID)
public class LightBulbMod {

  public static final String MODID = "tinylightbulbs";
  public static final Logger LOGGER = LogUtils.getLogger();

  public LightBulbMod(IEventBus modEventBus, ModContainer modContainer) {
    LightBulbRegistry.BLOCKS.register(modEventBus);
    LightBulbRegistry.ITEMS.register(modEventBus);
    LightBulbRegistry.CREATIVE_MODE_TABS.register(modEventBus);
//    modContainer.registerConfig(ModConfig.Type.COMMON, ConfigRegistryLight.CONFIG);
  }
}
