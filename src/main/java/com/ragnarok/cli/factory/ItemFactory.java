package com.ragnarok.cli.factory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragnarok.cli.model.Item;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class ItemFactory {
    private static final Map<String, Item> ITEM_DATABASE = new HashMap<>();

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            // 🌟 อ่านไฟล์จาก resources
            InputStream is = ItemFactory.class.getResourceAsStream("/items.json");
            List<Item> items = mapper.readValue(is, new TypeReference<List<Item>>() {
            });

            for (Item item : items) {
                ITEM_DATABASE.put(item.getName(), item);
            }
            System.out.println("✅ Loaded Items Database successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to load items.json");
            e.printStackTrace();
        }
    }

    public static Item getItem(String name) {
        return ITEM_DATABASE.get(name);
    }

    public static List<Item> getShopItems() {
        List<Item> shopItems = new ArrayList<>();
        for (Item item : ITEM_DATABASE.values()) {
            if ("CONSUMABLE".equals(item.getType()) || "WEAPON".equals(item.getType())) {
                shopItems.add(item);
            }
        }
        return shopItems;
    }
}