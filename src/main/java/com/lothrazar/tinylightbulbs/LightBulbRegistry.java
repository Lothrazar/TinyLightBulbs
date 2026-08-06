package com.lothrazar.tinylightbulbs;

import com.lothrazar.library.block.BlockFlib;
import com.lothrazar.library.item.BlockItemFlib;
import com.lothrazar.tinylightbulbs.block.BlockBulb;
import com.lothrazar.tinylightbulbs.block.BlockBulbLed;
import com.lothrazar.tinylightbulbs.block.BlockBulbPanel;
import com.lothrazar.tinylightbulbs.block.BlockBulbSolid;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LightBulbRegistry {

  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LightBulbMod.MODID);
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LightBulbMod.MODID);
  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LightBulbMod.MODID);

  // lightLevel uses hardcoded defaults: in 1.21.1, BlockStateBase.initCache() evaluates this
  // lambda during RegisterEvent, before configs are loaded from disk, so ConfigValue.get() throws.

  private static DeferredBlock<Block> regBulb(String name) {
    return BLOCKS.register(name, () -> new BlockBulb(
        Block.Properties.of().mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 15),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regLed(String name) {
    return BLOCKS.register(name, () -> new BlockBulbLed(
        Block.Properties.of().mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 14),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regPanel(String name) {
    return BLOCKS.register(name, () -> new BlockBulbPanel(
        Block.Properties.of().mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 14),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regBulbBlock(String name) {
    return BLOCKS.register(name, () -> new BlockBulbSolid(
        Block.Properties.of().mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 15),
        new BlockFlib.Settings()
            //.rotateColour(false)

    ));
  }

  // bulb_<color>
  public static final DeferredBlock<Block> BULB_WHITE      = regBulb("bulb_white");
  public static final DeferredBlock<Block> BULB_ORANGE     = regBulb("bulb_orange");
  public static final DeferredBlock<Block> BULB_MAGENTA    = regBulb("bulb_magenta");
  public static final DeferredBlock<Block> BULB_LIGHT_BLUE = regBulb("bulb_light_blue");
  public static final DeferredBlock<Block> BULB_YELLOW     = regBulb("bulb_yellow");
  public static final DeferredBlock<Block> BULB_LIME       = regBulb("bulb_lime");
  public static final DeferredBlock<Block> BULB_PINK       = regBulb("bulb_pink");
  public static final DeferredBlock<Block> BULB_GRAY       = regBulb("bulb_gray");
  public static final DeferredBlock<Block> BULB_LIGHT_GRAY = regBulb("bulb_light_gray");
  public static final DeferredBlock<Block> BULB_CYAN       = regBulb("bulb_cyan");
  public static final DeferredBlock<Block> BULB_PURPLE     = regBulb("bulb_purple");
  public static final DeferredBlock<Block> BULB_BLUE       = regBulb("bulb_blue");
  public static final DeferredBlock<Block> BULB_BROWN      = regBulb("bulb_brown");
  public static final DeferredBlock<Block> BULB_GREEN      = regBulb("bulb_green");
  public static final DeferredBlock<Block> BULB_RED        = regBulb("bulb_red");
  public static final DeferredBlock<Block> BULB_BLACK      = regBulb("bulb_black");

  // led_<color>
  public static final DeferredBlock<Block> LED_WHITE      = regLed("led_white");
  public static final DeferredBlock<Block> LED_ORANGE     = regLed("led_orange");
  public static final DeferredBlock<Block> LED_MAGENTA    = regLed("led_magenta");
  public static final DeferredBlock<Block> LED_LIGHT_BLUE = regLed("led_light_blue");
  public static final DeferredBlock<Block> LED_YELLOW     = regLed("led_yellow");
  public static final DeferredBlock<Block> LED_LIME       = regLed("led_lime");
  public static final DeferredBlock<Block> LED_PINK       = regLed("led_pink");
  public static final DeferredBlock<Block> LED_GRAY       = regLed("led_gray");
  public static final DeferredBlock<Block> LED_LIGHT_GRAY = regLed("led_light_gray");
  public static final DeferredBlock<Block> LED_CYAN       = regLed("led_cyan");
  public static final DeferredBlock<Block> LED_PURPLE     = regLed("led_purple");
  public static final DeferredBlock<Block> LED_BLUE       = regLed("led_blue");
  public static final DeferredBlock<Block> LED_BROWN      = regLed("led_brown");
  public static final DeferredBlock<Block> LED_GREEN      = regLed("led_green");
  public static final DeferredBlock<Block> LED_RED        = regLed("led_red");
  public static final DeferredBlock<Block> LED_BLACK      = regLed("led_black");

  // panel_<color>
  public static final DeferredBlock<Block> PANEL_WHITE      = regPanel("panel_white");
  public static final DeferredBlock<Block> PANEL_ORANGE     = regPanel("panel_orange");
  public static final DeferredBlock<Block> PANEL_MAGENTA    = regPanel("panel_magenta");
  public static final DeferredBlock<Block> PANEL_LIGHT_BLUE = regPanel("panel_light_blue");
  public static final DeferredBlock<Block> PANEL_YELLOW     = regPanel("panel_yellow");
  public static final DeferredBlock<Block> PANEL_LIME       = regPanel("panel_lime");
  public static final DeferredBlock<Block> PANEL_PINK       = regPanel("panel_pink");
  public static final DeferredBlock<Block> PANEL_GRAY       = regPanel("panel_gray");
  public static final DeferredBlock<Block> PANEL_LIGHT_GRAY = regPanel("panel_light_gray");
  public static final DeferredBlock<Block> PANEL_CYAN       = regPanel("panel_cyan");
  public static final DeferredBlock<Block> PANEL_PURPLE     = regPanel("panel_purple");
  public static final DeferredBlock<Block> PANEL_BLUE       = regPanel("panel_blue");
  public static final DeferredBlock<Block> PANEL_BROWN      = regPanel("panel_brown");
  public static final DeferredBlock<Block> PANEL_GREEN      = regPanel("panel_green");
  public static final DeferredBlock<Block> PANEL_RED        = regPanel("panel_red");
  public static final DeferredBlock<Block> PANEL_BLACK      = regPanel("panel_black");

  // bulb_block_<color>
  public static final DeferredBlock<Block> BULB_BLOCK_WHITE      = regBulbBlock("bulb_block_white");
  public static final DeferredBlock<Block> BULB_BLOCK_ORANGE     = regBulbBlock("bulb_block_orange");
  public static final DeferredBlock<Block> BULB_BLOCK_MAGENTA    = regBulbBlock("bulb_block_magenta");
  public static final DeferredBlock<Block> BULB_BLOCK_LIGHT_BLUE = regBulbBlock("bulb_block_light_blue");
  public static final DeferredBlock<Block> BULB_BLOCK_YELLOW     = regBulbBlock("bulb_block_yellow");
  public static final DeferredBlock<Block> BULB_BLOCK_LIME       = regBulbBlock("bulb_block_lime");
  public static final DeferredBlock<Block> BULB_BLOCK_PINK       = regBulbBlock("bulb_block_pink");
  public static final DeferredBlock<Block> BULB_BLOCK_GRAY       = regBulbBlock("bulb_block_gray");
  public static final DeferredBlock<Block> BULB_BLOCK_LIGHT_GRAY = regBulbBlock("bulb_block_light_gray");
  public static final DeferredBlock<Block> BULB_BLOCK_CYAN       = regBulbBlock("bulb_block_cyan");
  public static final DeferredBlock<Block> BULB_BLOCK_PURPLE     = regBulbBlock("bulb_block_purple");
  public static final DeferredBlock<Block> BULB_BLOCK_BLUE       = regBulbBlock("bulb_block_blue");
  public static final DeferredBlock<Block> BULB_BLOCK_BROWN      = regBulbBlock("bulb_block_brown");
  public static final DeferredBlock<Block> BULB_BLOCK_GREEN      = regBulbBlock("bulb_block_green");
  public static final DeferredBlock<Block> BULB_BLOCK_RED        = regBulbBlock("bulb_block_red");
  public static final DeferredBlock<Block> BULB_BLOCK_BLACK      = regBulbBlock("bulb_block_black");

  // items — bulb
  public static final DeferredItem<Item> BULB_WHITE_ITEM      = ITEMS.register("bulb_white",      () -> new BlockItemFlib(BULB_WHITE.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_ORANGE_ITEM     = ITEMS.register("bulb_orange",     () -> new BlockItemFlib(BULB_ORANGE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_MAGENTA_ITEM    = ITEMS.register("bulb_magenta",    () -> new BlockItemFlib(BULB_MAGENTA.get(),    new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIGHT_BLUE_ITEM = ITEMS.register("bulb_light_blue", () -> new BlockItemFlib(BULB_LIGHT_BLUE.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_YELLOW_ITEM     = ITEMS.register("bulb_yellow",     () -> new BlockItemFlib(BULB_YELLOW.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIME_ITEM       = ITEMS.register("bulb_lime",       () -> new BlockItemFlib(BULB_LIME.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_PINK_ITEM       = ITEMS.register("bulb_pink",       () -> new BlockItemFlib(BULB_PINK.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_GRAY_ITEM       = ITEMS.register("bulb_gray",       () -> new BlockItemFlib(BULB_GRAY.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIGHT_GRAY_ITEM = ITEMS.register("bulb_light_gray", () -> new BlockItemFlib(BULB_LIGHT_GRAY.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_CYAN_ITEM       = ITEMS.register("bulb_cyan",       () -> new BlockItemFlib(BULB_CYAN.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_PURPLE_ITEM     = ITEMS.register("bulb_purple",     () -> new BlockItemFlib(BULB_PURPLE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLUE_ITEM       = ITEMS.register("bulb_blue",       () -> new BlockItemFlib(BULB_BLUE.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BROWN_ITEM      = ITEMS.register("bulb_brown",      () -> new BlockItemFlib(BULB_BROWN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_GREEN_ITEM      = ITEMS.register("bulb_green",      () -> new BlockItemFlib(BULB_GREEN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_RED_ITEM        = ITEMS.register("bulb_red",        () -> new BlockItemFlib(BULB_RED.get(),        new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLACK_ITEM      = ITEMS.register("bulb_black",      () -> new BlockItemFlib(BULB_BLACK.get(),      new Item.Properties().useBlockDescriptionPrefix()));

  // items — led
  public static final DeferredItem<Item> LED_WHITE_ITEM      = ITEMS.register("led_white",      () -> new BlockItemFlib(LED_WHITE.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_ORANGE_ITEM     = ITEMS.register("led_orange",     () -> new BlockItemFlib(LED_ORANGE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_MAGENTA_ITEM    = ITEMS.register("led_magenta",    () -> new BlockItemFlib(LED_MAGENTA.get(),    new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIGHT_BLUE_ITEM = ITEMS.register("led_light_blue", () -> new BlockItemFlib(LED_LIGHT_BLUE.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_YELLOW_ITEM     = ITEMS.register("led_yellow",     () -> new BlockItemFlib(LED_YELLOW.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIME_ITEM       = ITEMS.register("led_lime",       () -> new BlockItemFlib(LED_LIME.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_PINK_ITEM       = ITEMS.register("led_pink",       () -> new BlockItemFlib(LED_PINK.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_GRAY_ITEM       = ITEMS.register("led_gray",       () -> new BlockItemFlib(LED_GRAY.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIGHT_GRAY_ITEM = ITEMS.register("led_light_gray", () -> new BlockItemFlib(LED_LIGHT_GRAY.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_CYAN_ITEM       = ITEMS.register("led_cyan",       () -> new BlockItemFlib(LED_CYAN.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_PURPLE_ITEM     = ITEMS.register("led_purple",     () -> new BlockItemFlib(LED_PURPLE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BLUE_ITEM       = ITEMS.register("led_blue",       () -> new BlockItemFlib(LED_BLUE.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BROWN_ITEM      = ITEMS.register("led_brown",      () -> new BlockItemFlib(LED_BROWN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_GREEN_ITEM      = ITEMS.register("led_green",      () -> new BlockItemFlib(LED_GREEN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_RED_ITEM        = ITEMS.register("led_red",        () -> new BlockItemFlib(LED_RED.get(),        new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BLACK_ITEM      = ITEMS.register("led_black",      () -> new BlockItemFlib(LED_BLACK.get(),      new Item.Properties().useBlockDescriptionPrefix()));

  // items — panel
  public static final DeferredItem<Item> PANEL_WHITE_ITEM      = ITEMS.register("panel_white",      () -> new BlockItemFlib(PANEL_WHITE.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_ORANGE_ITEM     = ITEMS.register("panel_orange",     () -> new BlockItemFlib(PANEL_ORANGE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_MAGENTA_ITEM    = ITEMS.register("panel_magenta",    () -> new BlockItemFlib(PANEL_MAGENTA.get(),    new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIGHT_BLUE_ITEM = ITEMS.register("panel_light_blue", () -> new BlockItemFlib(PANEL_LIGHT_BLUE.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_YELLOW_ITEM     = ITEMS.register("panel_yellow",     () -> new BlockItemFlib(PANEL_YELLOW.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIME_ITEM       = ITEMS.register("panel_lime",       () -> new BlockItemFlib(PANEL_LIME.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_PINK_ITEM       = ITEMS.register("panel_pink",       () -> new BlockItemFlib(PANEL_PINK.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_GRAY_ITEM       = ITEMS.register("panel_gray",       () -> new BlockItemFlib(PANEL_GRAY.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIGHT_GRAY_ITEM = ITEMS.register("panel_light_gray", () -> new BlockItemFlib(PANEL_LIGHT_GRAY.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_CYAN_ITEM       = ITEMS.register("panel_cyan",       () -> new BlockItemFlib(PANEL_CYAN.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_PURPLE_ITEM     = ITEMS.register("panel_purple",     () -> new BlockItemFlib(PANEL_PURPLE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BLUE_ITEM       = ITEMS.register("panel_blue",       () -> new BlockItemFlib(PANEL_BLUE.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BROWN_ITEM      = ITEMS.register("panel_brown",      () -> new BlockItemFlib(PANEL_BROWN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_GREEN_ITEM      = ITEMS.register("panel_green",      () -> new BlockItemFlib(PANEL_GREEN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_RED_ITEM        = ITEMS.register("panel_red",        () -> new BlockItemFlib(PANEL_RED.get(),        new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BLACK_ITEM      = ITEMS.register("panel_black",      () -> new BlockItemFlib(PANEL_BLACK.get(),      new Item.Properties().useBlockDescriptionPrefix()));

  // items — bulb_block
  public static final DeferredItem<Item> BULB_BLOCK_WHITE_ITEM      = ITEMS.register("bulb_block_white",      () -> new BlockItemFlib(BULB_BLOCK_WHITE.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_ORANGE_ITEM     = ITEMS.register("bulb_block_orange",     () -> new BlockItemFlib(BULB_BLOCK_ORANGE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_MAGENTA_ITEM    = ITEMS.register("bulb_block_magenta",    () -> new BlockItemFlib(BULB_BLOCK_MAGENTA.get(),    new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIGHT_BLUE_ITEM = ITEMS.register("bulb_block_light_blue", () -> new BlockItemFlib(BULB_BLOCK_LIGHT_BLUE.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_YELLOW_ITEM     = ITEMS.register("bulb_block_yellow",     () -> new BlockItemFlib(BULB_BLOCK_YELLOW.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIME_ITEM       = ITEMS.register("bulb_block_lime",       () -> new BlockItemFlib(BULB_BLOCK_LIME.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_PINK_ITEM       = ITEMS.register("bulb_block_pink",       () -> new BlockItemFlib(BULB_BLOCK_PINK.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_GRAY_ITEM       = ITEMS.register("bulb_block_gray",       () -> new BlockItemFlib(BULB_BLOCK_GRAY.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIGHT_GRAY_ITEM = ITEMS.register("bulb_block_light_gray", () -> new BlockItemFlib(BULB_BLOCK_LIGHT_GRAY.get(), new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_CYAN_ITEM       = ITEMS.register("bulb_block_cyan",       () -> new BlockItemFlib(BULB_BLOCK_CYAN.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_PURPLE_ITEM     = ITEMS.register("bulb_block_purple",     () -> new BlockItemFlib(BULB_BLOCK_PURPLE.get(),     new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BLUE_ITEM       = ITEMS.register("bulb_block_blue",       () -> new BlockItemFlib(BULB_BLOCK_BLUE.get(),       new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BROWN_ITEM      = ITEMS.register("bulb_block_brown",      () -> new BlockItemFlib(BULB_BLOCK_BROWN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_GREEN_ITEM      = ITEMS.register("bulb_block_green",      () -> new BlockItemFlib(BULB_BLOCK_GREEN.get(),      new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_RED_ITEM        = ITEMS.register("bulb_block_red",        () -> new BlockItemFlib(BULB_BLOCK_RED.get(),        new Item.Properties().useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BLACK_ITEM      = ITEMS.register("bulb_block_black",      () -> new BlockItemFlib(BULB_BLOCK_BLACK.get(),      new Item.Properties().useBlockDescriptionPrefix()));

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("tab", () ->
      CreativeModeTab.builder()
          .icon(() -> new ItemStack(BULB_WHITE.get()))
          .title(Component.translatable("itemGroup." + LightBulbMod.MODID))
          .displayItems((enabledFlags, populator) -> {
            for (var entry : ITEMS.getEntries()) {
              populator.accept(entry.get());
            }
          }).build());
}
