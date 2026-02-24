package com.ragnarok.cli.service;

import com.ragnarok.cli.model.Character;
import java.util.Random;

public class CombatService {
    private final Random rand = new Random();

    public void executeAttack(Character attacker, Character defender) {
        System.out.println("\n⚔️ [" + attacker.getName() + "] โจมตีใส่ [" + defender.getName() + "]!");

        // --- 1. ระบบแม่นยำและหลบหลีก (Hit & Flee) ---
        // สูตรพื้นฐาน: โอกาสโดน 80% + (DEX โจมตี) - (AGI ป้องกัน)
        int hitChance = 80 + attacker.getTotalDex() - defender.getTotalAgi();
        hitChance = Math.max(5, Math.min(100, hitChance)); // บังคับให้โอกาสโดนอยู่ระหว่าง 5% ถึง 100%

        int hitRoll = rand.nextInt(100) + 1; // ทอยเต๋า 1-100
        if (hitRoll > hitChance) {
            System.out.println("💨 MISS! [" + defender.getName() + "] อาศัยความไวหลบการโจมตีได้!");
            return; // จบเทิร์นทันที ไม่เกิดดาเมจ
        }

        // --- 2. ระบบคริติคอล (Critical) ---
        // โอกาสคริติคอลพื้นฐาน 1% + (LUK / 3)
        int critChance = 1 + (attacker.getTotalLuk() / 3);
        boolean isCrit = (rand.nextInt(100) + 1) <= critChance;

        // --- 3. คำนวณพลังโจมตี (STR & DEX) ---
        // ดาเมจแกว่งระหว่าง Min (ช่วยโดย DEX) ถึง Max (STR ล้วน)
        int minDamage = Math.max(1, (attacker.getTotalStr() / 2) + (attacker.getTotalDex() / 4));
        int maxDamage = Math.max(2, attacker.getTotalStr() + (attacker.getTotalStr() / 2));

        // สุ่มดาเมจที่ทำได้ในรอบนี้
        int rawDamage = minDamage + rand.nextInt(maxDamage - minDamage + 1);

        // --- 4. คำนวณพลังป้องกัน (VIT) ---
        int defense = defender.getTotalVit() / 2;
        int finalDamage;

        if (isCrit) {
            // ถ้าคริติคอล จะทะลุเกราะป้องกัน (ไม่หัก defense) และดาเมจ x2
            finalDamage = rawDamage * 2;
            System.out.println("💥 CRITICAL HIT!! ทะลวงจุดตาย! ทำดาเมจรุนแรงถึง [" + finalDamage + "] หน่วย!");
        } else {
            // โจมตีปกติ เอาดาเมจมาหักลบพลังป้องกัน
            finalDamage = Math.max(1, rawDamage - defense); // การันตีดาเมจเข้าอย่างน้อย 1 เสมอ
            System.out.println("🗡️ โจมตีเข้าเป้า! ทำดาเมจ [" + finalDamage + "] หน่วย!");
        }

        // --- 5. สร้างความเสียหาย ---
        defender.takeDamage(finalDamage);
    }

    public void executeSkill(Character attacker, Character defender, String skillName) {
        if (skillName.equals("Bash")) {
            System.out.println("\n💥 [" + attacker.getName() + "] รวบรวมพลังและใช้สกิล [Bash] อย่างรุนแรง!");

            // Bash: โจมตีแม่นยำ 100% (ไม่มีโอกาส MISS) และดาเมจ x1.5 ของ Max Damage
            int maxDamage = Math.max(2, attacker.getTotalStr() + (attacker.getTotalStr() / 2));
            int rawDamage = (int) (maxDamage * 1.5);

            // เจาะเกราะ (หักลบพลังป้องกันศัตรูน้อยลง)
            int defense = defender.getTotalVit() / 4;
            int finalDamage = Math.max(1, rawDamage - defense);

            System.out.println("🗡️ Bash เข้าเป้าอย่างจัง! ทำดาเมจ [" + finalDamage + "] หน่วย!");
            defender.takeDamage(finalDamage);
        }
        // อนาคตสามารถใช้ else if (skillName.equals("Firebolt")) มาต่อตรงนี้ได้เลยครับ!
    }
}