package com.ragnarok.cli.model;

import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Player extends Character {
    private int exp;
    private int maxExp;
    private static final int MAX_LEVEL = 99;
    private int zeny;
    private Map<String, Integer> inventory;
    private String equippedWeapon;
    private int weaponStr;
    private int statusPoint;

    public Player(String name) {
        super(name, 1, 150, 5);
        this.exp = 0;
        this.maxExp = 100;
        this.zeny = 0;
        this.inventory = new HashMap<>(); // เริ่มต้นกระเป๋าว่างเปล่า
        this.statusPoint = 0; // เริ่มต้นมี 0 แต้ม
        this.equippedWeapon = "มือเปล่า";
        this.weaponStr = 0;
        this.maxSp = 30 + (this.intStat * 5);
        this.sp = this.maxSp;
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
        this.level++;
        this.exp -= this.maxExp;
        this.maxExp += 50;

        // 🌟 แทนที่จะบวก STR ตรงๆ เราจะแจก Status Point 5 แต้มต่อเลเวลแทน
        this.statusPoint += 5;

        // ให้เลือดพื้นฐานเพิ่มนิดหน่อยตอนเลเวลอัป (ส่วนที่เหลือไปอัป VIT เอาเอง)
        this.maxHp += 10;
        this.maxSp += 5;
        this.hp = this.maxHp;
        this.sp = this.maxSp;

        System.out.println("\n🎉 LEVEL UP! 🎉 ตอนนี้คุณเลเวล " + this.level + " แล้ว!");
        System.out.println("⭐ ได้รับ 5 Status Points! (ไปที่เมืองเพื่ออัปสเตตัส)");
    }

    // 🌟 การ Override เพื่อให้ Service ดึงค่า STR รวมไปคำนวณดาเมจได้เลย
    @Override
    public int getStr() {
        return super.getStr() + this.weaponStr;
    }

    public void equipWeapon(String weaponName, int bonusStr) {
        this.equippedWeapon = weaponName;
        this.weaponStr = bonusStr;
        System.out.println("\n🗡️ สวมใส่ [" + weaponName + "] เรียบร้อยแล้ว! (พลังโจมตีรวม: " + getStr() + ")");
    }

    // ฟังก์ชันรับไอเทม
    public void obtainItem(String itemName, int amount) {
        // getOrDefault คือการเช็กว่ามีไอเทมนี้หรือยัง
        // ถ้าไม่มีให้เริ่มที่ 0 แล้วบวก amount
        int currentAmount = inventory.getOrDefault(itemName, 0);
        inventory.put(itemName, currentAmount + amount);
        System.out.println("\n🎁 ได้รับไอเทม: [" + itemName + "] x" + amount);
    }

    // เช็กว่ามีไอเทมในกระเป๋าพอไหม
    public boolean hasItem(String itemName, int amount) {
        return inventory.getOrDefault(itemName, 0) >= amount;
    }

    // ใช้ไอเทมและหักออกจากกระเป๋า
    public void consumeItem(String itemName, int amount) {
        if (hasItem(itemName, amount)) {
            int currentAmount = inventory.get(itemName);
            if (currentAmount == amount) {
                inventory.remove(itemName); // ถ้าใช้หมดพอดี ให้ลบชื่อออกจากกระเป๋าเลย
            } else {
                inventory.put(itemName, currentAmount - amount); // ถ้าเหลือ ก็อัปเดตตัวเลข
            }
        }
    }

}