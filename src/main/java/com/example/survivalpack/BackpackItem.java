package com.example.survivalpack;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BackpackItem extends Item {
    public BackpackItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider(
                    (id, inventory, p) -> new BackpackScreenHandler(id, inventory, stack, hand),
                    stack.getHoverName()));
        }
        return InteractionResult.SUCCESS;
    }

    /** Blocks backpacks from shulker boxes and bundles. */
    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }
}
