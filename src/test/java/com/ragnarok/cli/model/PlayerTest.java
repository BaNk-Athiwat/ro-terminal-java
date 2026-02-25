package com.ragnarok.cli.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    // เทสกรณีที่ 1: การใช้ SP เมื่อมี SP เพียงพอ
    @Test
    void testConsumeSp_Success() {
        // 1. Arrange (จัดเตรียม)
        Player player = new Player("TestHero");
        player.setMaxSp(50);
        player.setSp(50); // สมมติว่ามี SP เต็ม 50

        // 2. Act (ลงมือกระทำ)
        boolean isSuccess = player.consumeSp(10); // ลองเรียกคำสั่งใช้สกิลที่กิน 10 SP

        // 3. Assert (ตรวจสอบผลลัพธ์)
        // ตรวจสอบว่าเมธอดต้องคืนค่ากลับมาเป็น true
        assertTrue(isSuccess, "ควรคืนค่า true เพราะมี SP เพียงพอ");
        // ตรวจสอบว่า SP ต้องลดลงเหลือ 40 (จาก 50 ลบ 10)
        assertEquals(40, player.getSp(), "SP ต้องลดลงเหลือ 40 หน่วย");
    }

    // เทสกรณีที่ 2: การใช้ SP เมื่อมี SP ไม่พอ!
    @Test
    void testConsumeSp_NotEnough() {
        // 1. Arrange (จัดเตรียม)
        Player player = new Player("TestHero");
        player.setMaxSp(50);
        player.setSp(5); // สมมติว่าเหลือ SP แค่ 5 หน่วย (ใกล้หมดหลอด)

        // 2. Act (ลงมือกระทำ)
        boolean isSuccess = player.consumeSp(10); // ลองเรียกคำสั่งใช้สกิลที่กิน 10 SP

        // 3. Assert (ตรวจสอบผลลัพธ์)
        // ตรวจสอบว่าเมธอดต้องคืนค่ากลับมาเป็น false
        assertFalse(isSuccess, "ควรคืนค่า false เพราะ SP ไม่พอใช้สกิล");
        // ตรวจสอบว่า SP ต้องไม่ถูกหัก และเหลือ 5 เท่าเดิม
        assertEquals(5, player.getSp(), "SP ต้องเหลือเท่าเดิม ไม่ควรติดลบ");
    }

    // เทสกรณีที่ 3: กินยาฮีลเลือด เลือดต้องไม่ทะลุหลอด Max HP
    @Test
    void testHeal_ShouldNotExceedMaxHp() {
        // 1. Arrange (จัดเตรียม)
        Player player = new Player("TestHero");
        player.setMaxHp(100);
        player.setHp(80); // เลือดเหลือ 80

        // 2. Act (กระทำ)
        player.heal(50); // ลองกิน Red Potion ที่ฮีลเลือด 50 หน่วย

        // 3. Assert (ตรวจสอบ)
        // 80 + 50 = 130 แต่ระบบที่ดี เลือดต้องตันแค่ 100 (Max HP)
        assertEquals(100, player.getHp(), "เลือดหลังฮีลต้องไม่เกิน Max HP");
    }

    @Test
    void testTakeDamage_WithNegativeValue() {
        // 1. Arrange
        Player player = new Player("TestHero");
        player.setMaxHp(100);
        player.setHp(100);

        // 2. Act (ลองส่งดาเมจติดลบ เหมือนมอนสเตอร์ฮีลให้เรา)
        player.takeDamage(-50);

        // 3. Assert
        // ดาเมจติดลบ ไม่ควรทำให้เลือดเพิ่มขึ้นเป็น 150! ถ้าโค้ดเราไม่ดักไว้
        // เทสนี้จะพัง(Fail) ให้เราเห็นทันที
        assertEquals(100, player.getHp(), "รับดาเมจติดลบ เลือดต้องไม่เพิ่มขึ้น");
    }
}