package com.ragnarok.cli.model;

import lombok.Data;

@Data
public class MonsterData {
    private String name;
    private int level;
    private int maxHp;
    private int str;
    private int dropExp;
    private String dropItem;
    private double dropChance;
}