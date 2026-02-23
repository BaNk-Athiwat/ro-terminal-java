package com.ragnarok.cli.factory;

import com.ragnarok.cli.model.Item;
import java.util.HashMap;
import java.util.Map;
import java.util.List; // 🌟 อย่าลืม import
import java.util.ArrayList; // 🌟 อย่าลืม import

public class ItemFactory {
    private static final Map<String, Item> ITEM_DATABASE = new HashMap<>();

    static {
        // JUNK
        ITEM_DATABASE.put("Jellopy", new Item("Jellopy", "JUNK", 3, 0));
        ITEM_DATABASE.put("Fluff", new Item("Fluff", "JUNK", 5, 0));

        // CONSUMABLE
        ITEM_DATABASE.put("Red Potion", new Item("Red Potion", "CONSUMABLE", 50, 50));

        // WEAPON
        ITEM_DATABASE.put("Knife", new Item("Knife", "WEAPON", 150, 10));
        ITEM_DATABASE.put("Sword", new Item("Sword", "WEAPON", 500, 30));
    }

    public static Item getItem(String name) {
        return ITEM_DATABASE.get(name);
    }

    // 🌟 สิ่งที่เพิ่มเข้ามา: ดึงเฉพาะของที่ขายได้ในร้านค้า
    public static List<Item> getShopItems() {
        List<Item> shopItems = new ArrayList<>();
        for (Item item : ITEM_DATABASE.values()) {
            // กรองเอาเฉพาะยาและอาวุธ
            if ("CONSUMABLE".equals(item.getType()) || "WEAPON".equals(item.getType())) {
                shopItems.add(item);
            }
        }
        return shopItems;
    }
}