package com.lothrazar.tinylightbulbs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = LightBulbMod.MODID)
public class ModEvents {

  @SubscribeEvent
  public static void onDyeBlock(PlayerInteractEvent.RightClickBlock event) {
    if (event.getHand() != InteractionHand.MAIN_HAND) return;

    ItemStack held = event.getEntity().getItemInHand(event.getHand());
    if (!(held.getItem() instanceof DyeItem)) return;
    var dyeColor = held.get(DataComponents.DYE);
    if (dyeColor == null) return;

    Level level = event.getLevel();
    BlockPos pos = event.getPos();
    BlockState state = level.getBlockState(pos);

    Block newBlock = LightBulbColorMap.getDyedBlock(state.getBlock(), dyeColor);
    if (newBlock == null || newBlock == state.getBlock()) return;

    event.setCanceled(true);

    if (!level.isClientSide()) {
      BlockState newState = newBlock.defaultBlockState();
      if (state.hasProperty(BlockStateProperties.FACING) && newState.hasProperty(BlockStateProperties.FACING)) {
        newState = newState.setValue(BlockStateProperties.FACING, state.getValue(BlockStateProperties.FACING));
      }
      if (state.hasProperty(BlockStateProperties.WATERLOGGED) && newState.hasProperty(BlockStateProperties.WATERLOGGED)) {
        newState = newState.setValue(BlockStateProperties.WATERLOGGED, state.getValue(BlockStateProperties.WATERLOGGED));
      }
      level.setBlockAndUpdate(pos, newState);
      if (!event.getEntity().isCreative()) {
        held.shrink(1);
      }
    }
  }
}
