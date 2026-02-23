package com.ragnarok.cli.service;

import com.ragnarok.cli.model.Character;

public class CombatService {

    public void executeAttack(Character attacker, Character defender) {
        // 1. คำนวณดาเมจ
        int damage = attacker.getStr() * 2;

        System.out.println(
                "\n⚔️ [" + attacker.getName() + "] โจมตีใส่ [" + defender.getName() + "] โดนดาเมจ " + damage + "!");

        // 2. หักเลือด
        defender.takeDamage(damage);

        // 3. รายงานผล (โชว์ HP ที่เหลือเฉพาะตอนที่ยังไม่ตาย)
        if (!defender.isDead()) {
            System.out.println(
                    "❤️ HP [" + defender.getName() + "] เหลือ " + defender.getHp() + "/" + defender.getMaxHp());
        }
    }
}