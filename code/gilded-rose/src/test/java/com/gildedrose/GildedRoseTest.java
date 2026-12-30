
package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

    class GildedRoseTest {

        // name, sellIn, quality, sellIn after, quality after
        @ParameterizedTest
        @CsvSource({
                "Milk, 2, 5, 1, 4",
                "Milk, 1, 5, 0, 4",
                "Milk, 0, 5, -1, 3",
                "Milk, -1, 1, -2, 0",
                "Milk, 5, 0, 4, 0",
                "Milk, 5, -1, 4, -1",

                "Aged Brie, 1, 10, 0, 11",
                "Aged Brie, 0, 10, -1, 12",
                "Aged Brie, 10, 50, 9, 50",
                "Aged Brie, -1, 49, -2, 50",
                "Aged Brie, 5, 60, 4, 60",

                "Backstage passes to a TAFKAL80ETC concert, 11, 20, 10, 21",
                "Backstage passes to a TAFKAL80ETC concert, 10, 20, 9, 22",
                "Backstage passes to a TAFKAL80ETC concert, 6, 20, 5, 22",
                "Backstage passes to a TAFKAL80ETC concert, 5, 20, 4, 23",
                "Backstage passes to a TAFKAL80ETC concert, 5, 49, 4, 50",
                "Backstage passes to a TAFKAL80ETC concert, 1, 20, 0, 23",
                "Backstage passes to a TAFKAL80ETC concert, 0, 20, -1,0",

                "'Sulfuras, Hand of Ragnaros', 0, 80, 0, 80",
                "'Sulfuras, Hand of Ragnaros', -1, 80, -1, 80",

                "Conjured Mana Cake, 3, 6, 2, 4",
                "Conjured Mana Cake, 0, 6, -1, 2",
                "Conjured Mana Cake, 5, 1, 4, 0",
                "Conjured Mana Cake, 0, 3, -1, 0"
        })
        void updatesItemAfterOneNight(String name, int sellIn, int quality,
                                      int expectedSellIn, int expectedQuality) {
            Item item = new Item(name, sellIn, quality);

            new GildedRose(new Item[]{item}).updateQuality();

            assertEquals(expectedSellIn, item.sellIn);
            assertEquals(expectedQuality, item.quality);
        }
    }
