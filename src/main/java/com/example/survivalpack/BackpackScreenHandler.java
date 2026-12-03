package com.example.survivalpack;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

/**
 * Server-side menu. The client sees a vanilla 9x2 chest screen,
 * so no custom rendering code is needed.
 */
public class BackpackScreenHandler extends ChestMenu {
    private static final int SIZE = 18;
    private static final int OFFHAND_BUTTON = 40;

    private final ItemStack backpack;
    private final InteractionHand hand;

    public BackpackScreenHandler(int id, Inventory inventory, ItemStack backpack, InteractionHand hand) {
        super(MenuType.GENERIC_9x2, id, inventory, load(backpack), 2);
        this.backpack = backpack;
        this.hand = hand;

        SimpleContainer contents = (SimpleContainer) getContainer();
        for (int i = 0; i < SIZE; i++) {
            Slot old = slots.get(i);
            Slot filtered = new Slot(contents, i, old.x, old.y) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return isAllowed(stack);
                }
            };
            filtered.index = i;
            slots.set(i, filtered);
        }
        contents.addListener(changed -> save());
    }

    private static SimpleContainer load(ItemStack backpack) {
        SimpleContainer container = new SimpleContainer(SIZE);
        backpack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
                .copyInto(container.getItems());
        return container;
    }

    private static boolean isAllowed(ItemStack stack) {
        // False for backpacks and shulker boxes
        return stack.getItem().canFitInsideContainerItems();
    }

    private void save() {
        backpack.set(DataComponents.CONTAINER,
                ItemContainerContents.fromItems(((SimpleContainer) getContainer()).getItems()));
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive() && player.getItemInHand(hand) == backpack;
    }

    @Override
    public void clicked(int slotId, int button, ClickType type, Player player) {
        if (!stillValid(player)) return;
        // The open backpack cannot be moved, thrown or swapped
        if (slotId >= 0 && slotId < slots.size() && slots.get(slotId).getItem() == backpack) return;
        if (type == ClickType.SWAP) {
            ItemStack target = button == OFFHAND_BUTTON
                    ? player.getOffhandItem()
                    : player.getInventory().getItem(button);
            if (target == backpack) return;
        }
        super.clicked(slotId, button, type, player);
    }

    @Override
    public void removed(Player player) {
        save();
        super.removed(player);
    }
}
