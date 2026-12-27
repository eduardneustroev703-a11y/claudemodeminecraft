package com.example.mymod.story;

public enum StoryChapter {
    PROLOGUE("Пробуждение",
            "Вы очнулись в незнакомом лесу. Победите 5 зомби, чтобы выбраться отсюда."),
    KEY("Древний ключ",
            "Вы нашли древний ключ. Держите его в руке и откройте журнал, чтобы продолжить."),
    FINALE("Финал",
            "История завершена. Спасибо за игру!");

    private final String title;
    private final String text;

    StoryChapter(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }
}
