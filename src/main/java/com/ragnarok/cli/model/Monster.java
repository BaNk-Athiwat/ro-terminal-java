package com.ragnarok.cli.model;

import lombok.Getter;

@Getter // เพิ่ม Annotation นี้เพื่อให้ดึงค่า dropExp ได้
public class Monster extends Character {
    private int dropExp;

    // 🌟 สิ่งที่เพิ่มเข้ามา: ของดรอป และ โอกาสดรอป
    private String dropItem;
    private double dropChance; // ค่า 0.0 - 1.0 (เช่น 0.5 คือ 50%)

    public Monster(String name, int level, int maxHp, int str, int dropExp, String dropItem, double dropChance) {
        super(name, level, maxHp, str);
        this.dropExp = dropExp;
        this.dropItem = dropItem;
        this.dropChance = dropChance;
    }
}