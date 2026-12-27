package com.example.mymod.story;

import com.example.mymod.MyMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Set;

@Mod.EventBusSubscriber(modid = MyMod.MOD_ID)
public class StoryEvents {

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (!player.getInventory().hasAnyOf(Set.of(MyMod.STORY_JOURNAL.get()))) {
            player.getInventory().add(new ItemStack(MyMod.STORY_JOURNAL.get()));
        }
    }

    @SubscribeEvent
    public static void onZombieDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Zombie)) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) return;
        if (StoryManager.getChapter(player) != 0) return;

        int kills = StoryManager.getKills(player) + 1;
        StoryManager.setKills(player, kills);

        if (kills >= 5) {
            StoryManager.setChapter(player, 1);
            player.getInventory().add(new ItemStack(MyMod.ANCIENT_KEY.get()));
            player.sendSystemMessage(Component.literal("Вы нашли древний ключ! Откройте журнал."));
        } else {
            player.sendSystemMessage(Component.literal("Зомби побеждено: " + kills + "/5"));
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        if (!event.isWasDeath()) return;

        CompoundTag oldData = event.getOriginal().getPersistentData();
        CompoundTag newData = event.getEntity().getPersistentData();
        newData.putInt(StoryManager.CHAPTER_KEY, oldData.getInt(StoryManager.CHAPTER_KEY));
        newData.putInt(StoryManager.KILLS_KEY, oldData.getInt(StoryManager.KILLS_KEY));
    }
}
