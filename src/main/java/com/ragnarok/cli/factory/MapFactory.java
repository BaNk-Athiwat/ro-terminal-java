package com.ragnarok.cli.factory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragnarok.cli.model.GameMap;

import java.io.InputStream;
import java.util.List;

public class MapFactory {
    private static List<GameMap> MAP_DATABASE;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = MapFactory.class.getResourceAsStream("/maps.json");
            MAP_DATABASE = mapper.readValue(is, new TypeReference<List<GameMap>>() {
            });
            System.out.println("✅ Loaded Maps Database successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to load maps.json");
            e.printStackTrace();
        }
    }

    public static List<GameMap> getAllMaps() {
        return MAP_DATABASE;
    }
}