package com.gildedrose;

class GildedRose {
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";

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

        updateOrdinaryItem(item);
    }

    private static void updateAgedBrie(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
        item.sellIn -= 1;
        if (item.sellIn < 0 && item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
    }

    private static void updateBackstagePasses(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
        if (item.sellIn <= TICKET_FASTER_INCREASE_DAYS && item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
        if (item.sellIn <= TICKET_FASTEST_INCREASE_DAYS && item.quality < MAX_QUALITY) {
            item.quality += 1;
        }
        item.sellIn -= 1;
        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }

    private static void updateOrdinaryItem(Item item) {
        if (item.quality > 0) {
            item.quality -= 1;
        }
        item.sellIn -= 1;
        if (item.sellIn < 0 && item.quality > 0) {
            item.quality -= 1;
        }
    }
}
