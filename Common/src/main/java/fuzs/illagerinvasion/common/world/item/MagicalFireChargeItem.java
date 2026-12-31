package fuzs.illagerinvasion.common.world.item;

import fuzs.illagerinvasion.common.init.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FireChargeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.gameevent.GameEvent;

public class MagicalFireChargeItem extends FireChargeItem {

    public MagicalFireChargeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos blockPos = context.getClickedPos().relative(context.getClickedFace());
        if (ModRegistry.MAGIC_FIRE_BLOCK.value().defaultBlockState().canSurvive(level, blockPos)
                && BaseFireBlock.canBePlacedAt(level, blockPos, context.getHorizontalDirection())) {
            playSound(level, blockPos);
            level.setBlockAndUpdate(blockPos, ModRegistry.MAGIC_FIRE_BLOCK.value().defaultBlockState());
            level.gameEvent(context.getPlayer(), GameEvent.BLOCK_PLACE, blockPos);
            context.getItemInHand().consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.FAIL;
        }
    }
}
