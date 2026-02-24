package com.ragnarok.cli.model;

import lombok.Getter;

@Getter
public class Monster extends Character {
    private int dropExp;
    private String dropItem;
    private double dropChance;

    // 🌟 อัปเดต Constructor ให้รับค่าสเตตัสครบทุกตัว
    public Monster(String name, int level, int maxHp, int str, int agi, int vit, int intStat, int dex, int luk,
            int dropExp, String dropItem, double dropChance) {
        super(name, level, maxHp, str); // ส่งค่าพื้นฐานให้คลาส Character

        // เซ็ตค่าสเตตัสอื่นๆ
        this.agi = agi;
        this.vit = vit;
        this.intStat = intStat;
        this.dex = dex;
        this.luk = luk;

        this.dropExp = dropExp;
        this.dropItem = dropItem;
        this.dropChance = dropChance;
    }
}