package com.ragnarok.cli.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Player extends Character {
    private int exp;
    private int maxExp;

    // 1. กำหนดค่าคงที่ (Constant) สำหรับ Max Level
    private static final int MAX_LEVEL = 99;

    public Player(String name) {
        super(name, 1, 150, 5);
        this.exp = 0;
        this.maxExp = 100;
    }

    // 2. ปรับปรุงลอจิกรับ EXP เพื่อดักจับเลเวลตัน
    public void gainExp(int amount) {
        // ถ้าเลเวลตันแล้ว ไม่ต้องประมวลผลอะไรต่อ
        if (this.level >= MAX_LEVEL) {
            return;
        }

        this.exp += amount;
        System.out.println("✨ ได้รับ EXP: " + amount + " (รวม: " + this.exp + "/" + this.maxExp + ")");

        // เพิ่มเงื่อนไข && this.level < MAX_LEVEL เพื่อป้องกันการอัปเลเวลทะลุเพดาน
        while (this.exp >= this.maxExp && this.level < MAX_LEVEL) {
            levelUp();
        }

        // 3. จัดการสถานะหลังจากเลเวลตัน
        if (this.level >= MAX_LEVEL) {
            this.exp = 0; // เคลียร์หลอด EXP
            this.maxExp = 0; // ไม่ต้องการ EXP เพื่ออัปเลเวลอีกต่อไป
            System.out.println("🌟 ยินดีด้วย! คุณบรรลุเลเวลสูงสุด (" + MAX_LEVEL + ") แล้ว!");
        }
    }

    private void levelUp() {
        this.exp -= this.maxExp;
        this.level++;
        this.maxExp = this.level * 100;
        this.maxHp += 20;
        this.hp = this.maxHp;
        this.str += 2;

        System.out.println("\n🎉 LEVEL UP! [" + this.name + "] เลเวลอัปเป็น " + this.level + "!");
        System.out.println("💪 STR เพิ่มเป็น " + this.str + " | ❤️ Max HP เพิ่มเป็น " + this.maxHp);
    }
}