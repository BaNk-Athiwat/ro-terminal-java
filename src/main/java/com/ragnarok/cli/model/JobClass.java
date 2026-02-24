package com.ragnarok.cli.model;

import lombok.Data;

@Data
public class JobClass {
    private String id;
    private String name;
    private int bonusStr;
    private int bonusAgi;
    private int bonusVit;
    private int bonusInt;
    private int bonusDex;
    private int bonusLuk;
    private int bonusHp;
    private int bonusSp;

    // 🌟 สิ่งที่เพิ่มเข้ามา: ตัวแปรสำหรับผูกสกิล
    private String skillName;
    private int skillSpCost;
    private String skillDesc;
}