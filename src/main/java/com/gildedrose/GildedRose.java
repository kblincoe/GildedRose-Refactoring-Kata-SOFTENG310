package com.gildedrose;

// make magic numbers like 50 and 11 into readable values. 
private static final int MAX_QUALITY = 50;
private static final int BACKSTAGE_PASS_THRESHOLD_1 = 11;
private static final int BACKSTAGE_PASS_THRESHOLD_2 = 6;

// Make string num values for different item names
private static final String AGED_BRIE = "Aged Brie";
private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item curItem = items[i];

            if (!isItemAgedBrie(curItem)
                    && !isItemBackstagePass(curItem)) {
                decreaseItemQuality(curItem);
                continue;
            }

            if (curItem.quality < MAX_QUALITY) {
                curItem.quality = curItem.quality + 1;

                if (isItemBackstagePass(curItem)) {
                    if (curItem.sellIn < BACKSTAGE_PASS_THRESHOLD_1) {
                        improveQualityIfNeeded(curItem);

                    if (curItem.sellIn < BACKSTAGE_PASS_THRESHOLD_2) {
                        improveQualityIfNeeded(curItem);
                    }
                }
            }

            if (!isItemSulfuras(curItem)) {
                curItem.sellIn = curItem.sellIn - 1;
            }

            // item value improves over time if Brie, else it degrades
            if (curItem.sellIn < 0) {
                if (isItemAgedBrie(curItem)) {
                    improveQualityIfNeeded(curItem);
                    continue;
                }
                else {
                    if (!isItemBackstagePass(curItem)) {
                        decreaseItemQuality(curItem);
                    } else {
                        curItem.quality = 0;
                    }
                }
            }
        }
    private boolean isItemAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isItemSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean isItemBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASSES);
    }

    private void decreaseItemQuality(Item item) {
        if (item.quality > 0 && !isItemSulfuras(item)) {
            item.quality = item.quality - 1;
        }
    }

    private void improveQualityIfNeeded(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }
}
