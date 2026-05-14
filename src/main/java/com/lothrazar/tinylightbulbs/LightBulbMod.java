package com.lothrazar.tinylightbulbs;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

@Mod(LightBulbMod.MODID)
public class LightBulbMod {

  public static final String MODID = "tinylightbulbs";
  public static final Logger LOGGER = LogUtils.getLogger();

  public LightBulbMod(IEventBus modEventBus) {
    LightBulbRegistry.BLOCKS.register(modEventBus);
    LightBulbRegistry.ITEMS.register(modEventBus);
    LightBulbRegistry.CREATIVE_MODE_TABS.register(modEventBus);
    new ConfigRegistryLight();
    modEventBus.addListener(this::setupClient);
  }

  private void setupClient(final FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
      if (ConfigRegistryLight.SHIMMER.get() && ModList.get().isLoaded("shimmer")) {
        LightWrapper.shimmer();
      }
    });
  }
}
