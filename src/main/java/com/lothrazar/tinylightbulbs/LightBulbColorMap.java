package com.lothrazar.tinylightbulbs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;

public class LightBulbColorMap {

  // Check longer names first so "light_gray" is matched before "gray"
  private static final List<DyeColor> COLORS_BY_NAME_LENGTH = Arrays.stream(DyeColor.values())
      .sorted(Comparator.comparingInt(c -> -c.getName().length()))
      .toList();

  public static Block getDyedBlock(Block current, DyeColor newColor) {
    ResourceLocation id = BuiltInRegistries.BLOCK.getKey(current);
    if (id == null || !LightBulbMod.MODID.equals(id.getNamespace())) return null;

    String path = id.getPath();
    for (DyeColor color : COLORS_BY_NAME_LENGTH) {
      String suffix = "_" + color.getName();
      if (path.endsWith(suffix)) {
        String prefix = path.substring(0, path.length() - suffix.length());
        ResourceLocation newId = ResourceLocation.fromNamespaceAndPath(LightBulbMod.MODID, prefix + "_" + newColor.getName());
        return BuiltInRegistries.BLOCK.getOptional(newId).orElse(null);
      }
    }
    return null;
  }
}
