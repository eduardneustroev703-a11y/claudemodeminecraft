package com.example.mymod.story;

import net.minecraft.world.entity.player.Player;

public final class StoryManager {
    public static final String CHAPTER_KEY = "mymod_chapter";
    public static final String KILLS_KEY = "mymod_zombie_kills";

    private StoryManager() {
    }

    public static int getChapter(Player player) {
        return player.getPersistentData().getInt(CHAPTER_KEY);
    }

    public static void setChapter(Player player, int chapter) {
        player.getPersistentData().putInt(CHAPTER_KEY, chapter);
    }

    public static int getKills(Player player) {
        return player.getPersistentData().getInt(KILLS_KEY);
    }

    public static void setKills(Player player, int kills) {
        player.getPersistentData().putInt(KILLS_KEY, kills);
    }

    public static StoryChapter currentChapter(Player player) {
        StoryChapter[] chapters = StoryChapter.values();
        int index = Math.min(getChapter(player), chapters.length - 1);
        return chapters[index];
    }
}
