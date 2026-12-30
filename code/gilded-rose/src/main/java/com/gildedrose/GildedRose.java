package com.gildedrose;

class GildedRose {
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String CONJURED = "Conjured";
    private static final int MAX_QUALITY = 50;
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
            updateConjuredItem(item);
            return;
        }

        updateOrdinaryItem(item);
    }

    private static void updateAgedBrie(Item item) {
        increaseQuality(item);
        item.sellIn -= 1;
        if (item.sellIn < 0) {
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
        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }
    private static void updateConjuredItem(Item item) {
        decreaseQuality(item);       // Part 1: lose 2
        decreaseQuality(item);
        item.sellIn -= 1;            // one day passes
        if (item.sellIn < 0) {       // has the date passed?
            decreaseQuality(item);   // Part 2: lose 2 more
            decreaseQuality(item);
        }
    }

    private static void updateOrdinaryItem(Item item) {
        decreaseQuality(item);
        item.sellIn -= 1;
        if (item.sellIn < 0) {
            decreaseQuality(item);
        }
    }

    private static void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
    }

    private static void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality -= 1;
        }
    }
}
