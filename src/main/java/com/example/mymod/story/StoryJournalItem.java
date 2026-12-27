package com.example.mymod.story;

import com.example.mymod.MyMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Set;

public class StoryJournalItem extends Item {

    public StoryJournalItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            StoryChapter chapter = StoryManager.currentChapter(player);

            if (StoryManager.getChapter(player) == 1
                    && player.getInventory().hasAnyOf(Set.of(MyMod.ANCIENT_KEY.get()))) {
                player.getInventory().clearOrCountMatchingItems(
                        s -> s.is(MyMod.ANCIENT_KEY.get()), 1, player.getInventory());
                StoryManager.setChapter(player, 2);
                chapter = StoryChapter.FINALE;
            }

            player.sendSystemMessage(Component.literal("[" + chapter.getTitle() + "] " + chapter.getText()));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
