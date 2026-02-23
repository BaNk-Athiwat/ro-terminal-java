package com.ragnarok.cli.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Item {
    private String name;
    private String type; // เช่น "JUNK", "CONSUMABLE", "WEAPON"
    private int price; // ราคาซื้อ/ขาย
    private int effectValue; // พลังโจมตี(อาวุธ) หรือ ค่าฟื้นฟู(ยา)
}