package com.ragnarok.cli.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    private String name;
    private String type; // เช่น "JUNK", "CONSUMABLE", "WEAPON"
    private int price; // ราคาซื้อ/ขาย
    private int effectValue; // พลังโจมตี(อาวุธ) หรือ ค่าฟื้นฟู(ยา)
}