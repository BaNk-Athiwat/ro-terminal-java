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
        System.out.println("\n💥 [" + attacker.getName() + "] ใช้สกิล [" + skillName + "]!");

        int finalDamage = 0;
        boolean isHeal = false;

        switch (skillName) {
            case "First Aid": // Novice
                attacker.heal(20);
                isHeal = true;
                break;

            case "Bash": // Swordman (อิง STR)
                int bashMax = Math.max(2, attacker.getTotalStr() + (attacker.getTotalStr() / 2));
                finalDamage = Math.max(1, (int) (bashMax * 1.5) - (defender.getTotalVit() / 4));
                break;

            case "Firebolt": // Mage (อิง INT ล้วน ทะลุเกราะ 100%)
                finalDamage = Math.max(10, attacker.getTotalInt() * 3);
                System.out.println("🔥 ลูกไฟเวทมนตร์พุ่งทะลวงเป้าหมาย!");
                break;

            case "Envenom": // Thief (STR + DEX)
                int envMax = Math.max(2, attacker.getTotalStr() + attacker.getTotalDex());
                finalDamage = Math.max(1, envMax - (defender.getTotalVit() / 3));
                System.out.println("☠️ มีดอาบพิษทิ่มแทงศัตรูอย่างแม่นยำ!");
                break;

            case "Double Strafe": // Archer (อิง DEX ทำดาเมจ x2)
                int arrowDmg = Math.max(2, attacker.getTotalDex() * 2) - (defender.getTotalVit() / 2);
                finalDamage = Math.max(1, arrowDmg) * 2;
                System.out.println("🏹 ศรคู่พุ่งเจาะทะลวงเป้าหมาย 2 ฮิตติด!");
                break;

            case "Holy Light": // Acolyte (อิง INT + DEX)
                finalDamage = Math.max(5, (attacker.getTotalInt() * 2) + attacker.getTotalDex());
                System.out.println("✨ แสงศักดิ์สิทธิ์ชำระล้างศัตรู!");
                break;

            case "Mammonite": // Merchant (อิง STR รุนแรง x2)
                int mamMax = Math.max(2, attacker.getTotalStr() * 2);
                finalDamage = Math.max(1, mamMax - (defender.getTotalVit() / 2));
                System.out.println("💰 ฟาดด้วยถุงเงินอย่างรุนแรง!!");
                break;

            default:
                finalDamage = attacker.getTotalStr();
        }

        // ถ้าไม่ใช่สกิลฮีล ให้แสดงดาเมจและลดเลือดศัตรู
        if (!isHeal) {
            System.out.println("💥 สกิลเข้าเป้าอย่างจัง! ทำดาเมจ [" + finalDamage + "] หน่วย!");
            defender.takeDamage(finalDamage);
        }
    }
}