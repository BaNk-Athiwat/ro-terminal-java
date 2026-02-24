// Character.java (Base Class)
package com.ragnarok.cli.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public abstract class Character {
    protected String name;
    protected int level;
    protected int hp;
    protected int maxHp;
    protected int str = 1;
    protected int agi = 1;
    protected int vit = 1;
    protected int intStat = 1; // ใช้คำว่า intStat เพราะ int เป็นคำสงวนใน Java
    protected int dex = 1;
    protected int luk = 1;
    protected int sp;
    protected int maxSp;

    public int getTotalStr() {
        return this.str;
    }

    public int getTotalAgi() {
        return this.agi;
    }

    public int getTotalVit() {
        return this.vit;
    }

    public int getTotalInt() {
        return this.intStat;
    }

    public int getTotalDex() {
        return this.dex;
    }

    public int getTotalLuk() {
        return this.luk;
    }

    public Character(String name, int level, int maxHp, int str) {
        this.name = name;
        this.level = level;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.str = str;
    }

    // Business Logic ที่ไม่ใช่ Getter/Setter ให้คงไว้เหมือนเดิม
    public boolean isDead() {
        return hp <= 0;
    }

    public void takeDamage(int damage) {
        this.hp = Math.max(0, this.hp - damage);
    }

    public void healFull() {
        this.hp = this.maxHp;
        this.sp = this.maxSp;
    }

    public void heal(int amount) {
        // ใช้ Math.min เพื่อป้องกันไม่ให้เลือดทะลุหลอด (Max HP)
        this.hp = Math.min(this.maxHp, this.hp + amount);
        System.out.println("💚 ฟื้นฟู HP " + amount + " หน่วย! (HP: " + this.hp + "/" + this.maxHp + ")");
    }

    // 🌟 เพิ่มเมธอดสำหรับลด SP เวลาใช้สกิล (ส่งกลับเป็น true ถ้า SP พอ)
    public boolean consumeSp(int amount) {
        if (this.sp >= amount) {
            this.sp -= amount;
            return true;
        }
        return false;
    }

    // 🌟 เพิ่มเมธอดสำหรับฟื้นฟู SP (เช่น ตอนกิน Blue Potion)
    public void healSp(int amount) {
        this.sp = Math.min(this.maxSp, this.sp + amount);
        System.out.println("💙 ฟื้นฟู SP " + amount + " หน่วย! (SP: " + this.sp + "/" + this.maxSp + ")");
    }
}