package com.lothrazar.tinylightbulbs;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ConfigRegistryLight {

  static final ModConfigSpec CONFIG;
  static {
    final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    BUILDER.comment("General settings.  All configs require game restart").push(LightBulbMod.MODID);
    BUILDER.pop();
    CONFIG = BUILDER.build();
  }
}
