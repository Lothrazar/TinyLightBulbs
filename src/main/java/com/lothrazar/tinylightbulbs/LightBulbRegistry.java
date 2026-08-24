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
    return BLOCKS.registerBlock(name, props -> new BlockBulb(
        props.mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 15),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regLed(String name) {
    return BLOCKS.registerBlock(name, props -> new BlockBulbLed(
        props.mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 14),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regPanel(String name) {
    return BLOCKS.registerBlock(name, props -> new BlockBulbPanel(
        props.mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 14),
        new BlockFlib.Settings()));
  }

  private static DeferredBlock<Block> regBulbBlock(String name) {
    return BLOCKS.registerBlock(name, props -> new BlockBulbSolid(
        props.mapColor(MapColor.NONE).instrument(NoteBlockInstrument.HAT).lightLevel(t -> 15),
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
  public static final DeferredItem<Item> BULB_WHITE_ITEM      = ITEMS.registerItem("bulb_white",      props -> new BlockItemFlib(BULB_WHITE.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_ORANGE_ITEM     = ITEMS.registerItem("bulb_orange",     props -> new BlockItemFlib(BULB_ORANGE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_MAGENTA_ITEM    = ITEMS.registerItem("bulb_magenta",    props -> new BlockItemFlib(BULB_MAGENTA.get(),    props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIGHT_BLUE_ITEM = ITEMS.registerItem("bulb_light_blue", props -> new BlockItemFlib(BULB_LIGHT_BLUE.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_YELLOW_ITEM     = ITEMS.registerItem("bulb_yellow",     props -> new BlockItemFlib(BULB_YELLOW.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIME_ITEM       = ITEMS.registerItem("bulb_lime",       props -> new BlockItemFlib(BULB_LIME.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_PINK_ITEM       = ITEMS.registerItem("bulb_pink",       props -> new BlockItemFlib(BULB_PINK.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_GRAY_ITEM       = ITEMS.registerItem("bulb_gray",       props -> new BlockItemFlib(BULB_GRAY.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_LIGHT_GRAY_ITEM = ITEMS.registerItem("bulb_light_gray", props -> new BlockItemFlib(BULB_LIGHT_GRAY.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_CYAN_ITEM       = ITEMS.registerItem("bulb_cyan",       props -> new BlockItemFlib(BULB_CYAN.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_PURPLE_ITEM     = ITEMS.registerItem("bulb_purple",     props -> new BlockItemFlib(BULB_PURPLE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLUE_ITEM       = ITEMS.registerItem("bulb_blue",       props -> new BlockItemFlib(BULB_BLUE.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BROWN_ITEM      = ITEMS.registerItem("bulb_brown",      props -> new BlockItemFlib(BULB_BROWN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_GREEN_ITEM      = ITEMS.registerItem("bulb_green",      props -> new BlockItemFlib(BULB_GREEN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_RED_ITEM        = ITEMS.registerItem("bulb_red",        props -> new BlockItemFlib(BULB_RED.get(),        props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLACK_ITEM      = ITEMS.registerItem("bulb_black",      props -> new BlockItemFlib(BULB_BLACK.get(),      props.useBlockDescriptionPrefix()));

  // items — led
  public static final DeferredItem<Item> LED_WHITE_ITEM      = ITEMS.registerItem("led_white",      props -> new BlockItemFlib(LED_WHITE.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_ORANGE_ITEM     = ITEMS.registerItem("led_orange",     props -> new BlockItemFlib(LED_ORANGE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_MAGENTA_ITEM    = ITEMS.registerItem("led_magenta",    props -> new BlockItemFlib(LED_MAGENTA.get(),    props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIGHT_BLUE_ITEM = ITEMS.registerItem("led_light_blue", props -> new BlockItemFlib(LED_LIGHT_BLUE.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_YELLOW_ITEM     = ITEMS.registerItem("led_yellow",     props -> new BlockItemFlib(LED_YELLOW.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIME_ITEM       = ITEMS.registerItem("led_lime",       props -> new BlockItemFlib(LED_LIME.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_PINK_ITEM       = ITEMS.registerItem("led_pink",       props -> new BlockItemFlib(LED_PINK.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_GRAY_ITEM       = ITEMS.registerItem("led_gray",       props -> new BlockItemFlib(LED_GRAY.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_LIGHT_GRAY_ITEM = ITEMS.registerItem("led_light_gray", props -> new BlockItemFlib(LED_LIGHT_GRAY.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_CYAN_ITEM       = ITEMS.registerItem("led_cyan",       props -> new BlockItemFlib(LED_CYAN.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_PURPLE_ITEM     = ITEMS.registerItem("led_purple",     props -> new BlockItemFlib(LED_PURPLE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BLUE_ITEM       = ITEMS.registerItem("led_blue",       props -> new BlockItemFlib(LED_BLUE.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BROWN_ITEM      = ITEMS.registerItem("led_brown",      props -> new BlockItemFlib(LED_BROWN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_GREEN_ITEM      = ITEMS.registerItem("led_green",      props -> new BlockItemFlib(LED_GREEN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_RED_ITEM        = ITEMS.registerItem("led_red",        props -> new BlockItemFlib(LED_RED.get(),        props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> LED_BLACK_ITEM      = ITEMS.registerItem("led_black",      props -> new BlockItemFlib(LED_BLACK.get(),      props.useBlockDescriptionPrefix()));

  // items — panel
  public static final DeferredItem<Item> PANEL_WHITE_ITEM      = ITEMS.registerItem("panel_white",      props -> new BlockItemFlib(PANEL_WHITE.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_ORANGE_ITEM     = ITEMS.registerItem("panel_orange",     props -> new BlockItemFlib(PANEL_ORANGE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_MAGENTA_ITEM    = ITEMS.registerItem("panel_magenta",    props -> new BlockItemFlib(PANEL_MAGENTA.get(),    props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIGHT_BLUE_ITEM = ITEMS.registerItem("panel_light_blue", props -> new BlockItemFlib(PANEL_LIGHT_BLUE.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_YELLOW_ITEM     = ITEMS.registerItem("panel_yellow",     props -> new BlockItemFlib(PANEL_YELLOW.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIME_ITEM       = ITEMS.registerItem("panel_lime",       props -> new BlockItemFlib(PANEL_LIME.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_PINK_ITEM       = ITEMS.registerItem("panel_pink",       props -> new BlockItemFlib(PANEL_PINK.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_GRAY_ITEM       = ITEMS.registerItem("panel_gray",       props -> new BlockItemFlib(PANEL_GRAY.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_LIGHT_GRAY_ITEM = ITEMS.registerItem("panel_light_gray", props -> new BlockItemFlib(PANEL_LIGHT_GRAY.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_CYAN_ITEM       = ITEMS.registerItem("panel_cyan",       props -> new BlockItemFlib(PANEL_CYAN.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_PURPLE_ITEM     = ITEMS.registerItem("panel_purple",     props -> new BlockItemFlib(PANEL_PURPLE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BLUE_ITEM       = ITEMS.registerItem("panel_blue",       props -> new BlockItemFlib(PANEL_BLUE.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BROWN_ITEM      = ITEMS.registerItem("panel_brown",      props -> new BlockItemFlib(PANEL_BROWN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_GREEN_ITEM      = ITEMS.registerItem("panel_green",      props -> new BlockItemFlib(PANEL_GREEN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_RED_ITEM        = ITEMS.registerItem("panel_red",        props -> new BlockItemFlib(PANEL_RED.get(),        props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> PANEL_BLACK_ITEM      = ITEMS.registerItem("panel_black",      props -> new BlockItemFlib(PANEL_BLACK.get(),      props.useBlockDescriptionPrefix()));

  // items — bulb_block
  public static final DeferredItem<Item> BULB_BLOCK_WHITE_ITEM      = ITEMS.registerItem("bulb_block_white",      props -> new BlockItemFlib(BULB_BLOCK_WHITE.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_ORANGE_ITEM     = ITEMS.registerItem("bulb_block_orange",     props -> new BlockItemFlib(BULB_BLOCK_ORANGE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_MAGENTA_ITEM    = ITEMS.registerItem("bulb_block_magenta",    props -> new BlockItemFlib(BULB_BLOCK_MAGENTA.get(),    props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIGHT_BLUE_ITEM = ITEMS.registerItem("bulb_block_light_blue", props -> new BlockItemFlib(BULB_BLOCK_LIGHT_BLUE.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_YELLOW_ITEM     = ITEMS.registerItem("bulb_block_yellow",     props -> new BlockItemFlib(BULB_BLOCK_YELLOW.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIME_ITEM       = ITEMS.registerItem("bulb_block_lime",       props -> new BlockItemFlib(BULB_BLOCK_LIME.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_PINK_ITEM       = ITEMS.registerItem("bulb_block_pink",       props -> new BlockItemFlib(BULB_BLOCK_PINK.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_GRAY_ITEM       = ITEMS.registerItem("bulb_block_gray",       props -> new BlockItemFlib(BULB_BLOCK_GRAY.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_LIGHT_GRAY_ITEM = ITEMS.registerItem("bulb_block_light_gray", props -> new BlockItemFlib(BULB_BLOCK_LIGHT_GRAY.get(), props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_CYAN_ITEM       = ITEMS.registerItem("bulb_block_cyan",       props -> new BlockItemFlib(BULB_BLOCK_CYAN.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_PURPLE_ITEM     = ITEMS.registerItem("bulb_block_purple",     props -> new BlockItemFlib(BULB_BLOCK_PURPLE.get(),     props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BLUE_ITEM       = ITEMS.registerItem("bulb_block_blue",       props -> new BlockItemFlib(BULB_BLOCK_BLUE.get(),       props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BROWN_ITEM      = ITEMS.registerItem("bulb_block_brown",      props -> new BlockItemFlib(BULB_BLOCK_BROWN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_GREEN_ITEM      = ITEMS.registerItem("bulb_block_green",      props -> new BlockItemFlib(BULB_BLOCK_GREEN.get(),      props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_RED_ITEM        = ITEMS.registerItem("bulb_block_red",        props -> new BlockItemFlib(BULB_BLOCK_RED.get(),        props.useBlockDescriptionPrefix()));
  public static final DeferredItem<Item> BULB_BLOCK_BLACK_ITEM      = ITEMS.registerItem("bulb_block_black",      props -> new BlockItemFlib(BULB_BLOCK_BLACK.get(),      props.useBlockDescriptionPrefix()));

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
