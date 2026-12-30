package com.gildedrose;

class GildedRose {
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String CONJURED = "Conjured";

    private static final int MAX_QUALITY = 50;
    private static final int ORDINARY_DAILY_LOSS = 1;
    private static final int CONJURED_DAILY_LOSS = ORDINARY_DAILY_LOSS * 2;
    private static final int TICKET_FASTER_INCREASE_DAYS = 10;
    private static final int TICKET_FASTEST_INCREASE_DAYS = 5;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    private static void updateItem(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }

        if (item.name.equals(AGED_BRIE)) {
            updateAgedBrie(item);
            return;
        }

        if (item.name.equals(BACKSTAGE_PASSES)) {
            updateBackstagePasses(item);
            return;
        }

        if (item.name.startsWith(CONJURED)) {
            degradeItem(item, CONJURED_DAILY_LOSS);
            return;
        }

        degradeItem(item, ORDINARY_DAILY_LOSS);
    }

    private static void updateAgedBrie(Item item) {
        increaseQuality(item);
        item.sellIn -= 1;
        if (isPastSellByDate(item)) {
            increaseQuality(item);
        }
    }

    private static void updateBackstagePasses(Item item) {
        increaseQuality(item);
        if (item.sellIn <= TICKET_FASTER_INCREASE_DAYS) {
            increaseQuality(item);
        }
        if (item.sellIn <= TICKET_FASTEST_INCREASE_DAYS) {
            increaseQuality(item);
        }
        item.sellIn -= 1;
        if (isPastSellByDate(item)) {
            item.quality = 0;
        }
    }

    private static void degradeItem(Item item, int dailyLoss) {
        decreaseQuality(item, dailyLoss);
        item.sellIn -= 1;
        if (isPastSellByDate(item)) {
            decreaseQuality(item, dailyLoss);
        }
    }

    private static void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
    }

    private static void decreaseQuality(Item item, int amount) {
        if (item.quality > 0) {
            item.quality = Math.max(0, item.quality - amount);
        }
    }

    private static boolean isPastSellByDate(Item item) {
        return item.sellIn < 0;
    }
}
