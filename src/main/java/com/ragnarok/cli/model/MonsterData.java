package com.ragnarok.cli.model;

import lombok.Data;

@Data
public class MonsterData {
    private String name;
    private int level;
    private int maxHp;
    private int str;

    // 🌟 เพิ่ม 5 สเตตัสใหม่เข้ามา
    private int agi;
    private int vit;
    private int intStat; // ชื่อต้องตรงกับตัวแปรนี้เป๊ะๆ ตอนเขียน JSON
    private int dex;
    private int luk;

    private int dropExp;
    private String dropItem;
    private double dropChance;
}