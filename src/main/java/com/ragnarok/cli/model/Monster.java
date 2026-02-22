package com.ragnarok.cli.model;

import lombok.Getter;

@Getter // เพิ่ม Annotation นี้เพื่อให้ดึงค่า dropExp ได้
public class Monster extends Character {
    private int dropExp;

    public Monster(String name, int level, int maxHp, int str, int dropExp) {
        super(name, level, maxHp, str);
        this.dropExp = dropExp;
    }
}