package com.ragnarok.cli.factory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragnarok.cli.model.GameMap;
import com.ragnarok.cli.model.Monster;
import com.ragnarok.cli.model.MonsterData;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MonsterFactory {
    private static final Map<String, MonsterData> MONSTER_DATABASE = new HashMap<>();
    private static final Random rand = new Random();

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = MonsterFactory.class.getResourceAsStream("/monsters.json");
            List<MonsterData> monsters = mapper.readValue(is, new TypeReference<List<MonsterData>>() {
            });

            for (MonsterData data : monsters) {
                MONSTER_DATABASE.put(data.getName(), data);
            }
            System.out.println("✅ Loaded Monsters Database successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to load monsters.json");
            e.printStackTrace();
        }
    }

    // ฟังก์ชันเดิม (ใช้ไปพลางๆ ก่อนจนกว่าระบบแผนที่จะเสร็จ)
    public static Monster spawnRandomMonster() {
        // แรนด้อมหยิบ Blueprint มา 1 ตัวจากที่มีทั้งหมด
        Object[] keys = MONSTER_DATABASE.keySet().toArray();
        String randomKey = (String) keys[rand.nextInt(keys.length)];
        return createMonster(randomKey);
    }

    // 🌟 พระเอกตัวจริง: สร้างมอนสเตอร์โดยอิงจากแผนที่ (เตรียมไว้ใช้สเต็ปหน้า)
    public static Monster spawnMonsterFromMap(GameMap map) {
        List<String> spawnList = map.getSpawnList();
        String randomMonsterName = spawnList.get(rand.nextInt(spawnList.size()));
        return createMonster(randomMonsterName);
    }

    // Helper method สำหรับสร้าง Instance ใหม่
    private static Monster createMonster(String name) {
        MonsterData data = MONSTER_DATABASE.get(name);
        return new Monster(
                data.getName(), data.getLevel(), data.getMaxHp(),
                data.getStr(), data.getDropExp(), data.getDropItem(), data.getDropChance());
    }
}