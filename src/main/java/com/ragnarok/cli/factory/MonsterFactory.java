package com.ragnarok.cli.factory;

import com.ragnarok.cli.model.Monster;
import java.util.Random;

public class MonsterFactory {
    private static final Random rand = new Random();

    // ลอจิกการสุ่มมอนสเตอร์แบบรวมศูนย์
    public static Monster spawnRandomMonster() {
        int roll = rand.nextInt(100); // สุ่มเลข 0-99

        if (roll < 50) {
            // โอกาส 50%
            return new Monster("Poring", 1, 30, 2, 10, "Jellopy", 0.7);
        } else if (roll < 85) {
            // โอกาส 35%
            return new Monster("Fabre", 2, 40, 3, 15, "Fluff", 0.5);
        } else {
            // โอกาส 15% (เพิ่มมอนสเตอร์ใหม่ได้ง่ายๆ ตรงนี้เลย!)
            return new Monster("Lunatic", 3, 50, 4, 25, "Clover", 0.4);
        }
    }

    // อนาคตสามารถเพิ่ม spawnBoss() หรือ spawnMonsterByMapLevel() ได้
}