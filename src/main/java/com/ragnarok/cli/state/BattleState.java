package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.factory.MonsterFactory;
import com.ragnarok.cli.model.GameMap;
import com.ragnarok.cli.model.JobClass;
import com.ragnarok.cli.model.Monster;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.service.CombatService;

import java.util.Scanner;

public class BattleState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;
    private final Monster monster;
    private final CombatService combatService;
    private final GameMap currentMap;

    // 🌟 1. เพิ่ม Flag เพื่อเช็กว่าการต่อสู้จบหรือยัง
    private boolean battleEnded;

    public BattleState(GameManager manager, GameMap currentMap) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
        this.combatService = new CombatService();
        this.currentMap = currentMap;
        this.battleEnded = false; // เริ่มต้นยังสู้ไม่จบ

        this.monster = MonsterFactory.spawnMonsterFromMap(currentMap);
        System.out.println(
                "\n⚠️ อันตราย! คุณพบ [" + monster.getName() + "] ปรากฏตัวขึ้นใน " + currentMap.getName() + "!");
    }

    @Override
    public void render() {
        // 🌟 2. แยกระบบแสดงผล ถ้าสู้จบแล้วให้โชว์เมนูฟาร์มต่อ
        if (battleEnded) {
            System.out.println("\n======================================");
            System.out.println("🎉 การต่อสู้จบลงแล้ว! คุณต้องการทำอะไรต่อ?");
            System.out.println("======================================");
            System.out.println("[1] ⚔️ เดินหามอนสเตอร์ตัวต่อไปใน [" + currentMap.getName() + "]");
            System.out.println("[2] 🗺️ กลับไปหน้า World Map (เลือกแผนที่ใหม่)");
            System.out.println("[3] 🏰 กลับเมือง Prontera (ฟื้นฟูเลือด/ขายของ)");
            System.out.print("เลือกคำสั่ง (1-3): ");
        } else {
            // เมนูต่อสู้แบบเดิม
            System.out.println("\n--- ⚔️ BATTLE PHASE ⚔️ ---");
            System.out.println("🧑 " + player.getName() + " | HP: " + player.getHp() + "/" + player.getMaxHp()
                    + " | SP: " + player.getSp() + "/" + player.getMaxSp());
            System.out.println("👾 " + monster.getName() + " | HP: " + monster.getHp() + "/" + monster.getMaxHp());
            System.out.println("--------------------------");
            System.out.println("[1] 🗡️ โจมตี (Attack)");
            System.out.println("[2] 🏃 หนี (Flee)");

            int redPotionCount = player.getInventory().getOrDefault("Red Potion", 0);
            int bluePotionCount = player.getInventory().getOrDefault("Blue Potion", 0);

            System.out.println("[3] 🧪 ใช้ Red Potion (มี: " + redPotionCount + " ขวด)");
            System.out.println("[4] 💙 ใช้ Blue Potion (มี: " + bluePotionCount + " ขวด)");

            JobClass myJob = player.getJobClass();
            System.out.println("[5] 💥 ใช้สกิล " + myJob.getSkillName() + " (ใช้ " + myJob.getSkillSpCost() + " SP) - "
                    + myJob.getSkillDesc());
            System.out.print("เลือกการกระทำ: ");
        }
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        // 🌟 3. แยกลอจิกการรับคำสั่ง
        if (battleEnded) {
            switch (input) {
                case "1":
                    System.out.println("\nออกเดินสำรวจต่อไป...");
                    // 🌟 ทริคของ State Pattern: สร้างตัวเองซ้ำพร้อมโยนแมพเดิมเข้าไป!
                    manager.changeState(new BattleState(manager, currentMap));
                    break;
                case "2":
                    manager.changeState(new MapSelectionState(manager));
                    break;
                case "3":
                    System.out.println("\nเดินทางกลับเมือง Prontera...");
                    manager.changeState(new TownState(manager));
                    break;
                default:
                    System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
            }
        } else {
            // ... (ลอจิกโจมตีและหนีแบบเดิมเป๊ะๆ) ...
            switch (input) {
                case "1":
                    combatService.executeAttack(player, monster);
                    if (!monster.isDead())
                        combatService.executeAttack(monster, player);
                    break;
                case "2":
                    System.out.println("\n💨 คุณวิ่งหนีกลับเมืองอย่างสุดชีวิต!");
                    manager.changeState(new TownState(manager));
                    break;
                case "3":
                    if (player.hasItem("Red Potion", 1)) {
                        System.out.println("\n🧪 คุณดื่ม Red Potion!");
                        player.consumeItem("Red Potion", 1);
                        player.heal(50);
                        if (!monster.isDead())
                            combatService.executeAttack(monster, player);
                    } else {
                        System.out.println("\n❌ คุณไม่มี Red Potion!");
                    }
                    break;
                case "4":
                    if (player.hasItem("Blue Potion", 1)) {
                        System.out.println("\n💙 คุณดื่ม Blue Potion!");
                        player.consumeItem("Blue Potion", 1);
                        player.healSp(30);
                        if (!monster.isDead())
                            combatService.executeAttack(monster, player);
                    } else {
                        System.out.println("\n❌ คุณไม่มี Blue Potion!");
                    }
                    break;
                case "5":
                    JobClass myJob = player.getJobClass();

                    // 🌟 หัก SP ตามค่าร่ายของสกิลนั้นๆ
                    if (player.consumeSp(myJob.getSkillSpCost())) {

                        // 🌟 ส่งชื่อสกิลไปให้ CombatService
                        combatService.executeSkill(player, monster, myJob.getSkillName());

                        // ถ้ายิงสกิลใส่มอนสเตอร์แล้วมันยังไม่ตาย ให้มันตีสวน (ยกเว้น First Aid ของ
                        // Novice ที่เป็นการฮีลเฉยๆ)
                        if (!monster.isDead()) {
                            combatService.executeAttack(monster, player);
                        }
                    } else {
                        System.out.println(
                                "\n❌ SP ของคุณไม่พอสำหรับการใช้สกิล! (ต้องการ " + myJob.getSkillSpCost() + " SP)");
                    }
                    break;
                default:
                    System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
            }
        }
    }

    @Override
    public void update() {
        // 🌟 4. เช็กการตายเฉพาะตอนที่ยังสู้ไม่จบ
        if (!battleEnded) {
            if (monster.isDead()) {
                System.out.println("\n💀 คุณเอาชนะ [" + monster.getName() + "] ได้!");
                player.gainExp(monster.getDropExp());

                double roll = Math.random();
                if (roll <= monster.getDropChance()) {
                    player.obtainItem(monster.getDropItem(), 1);
                } else {
                    System.out.println("💨 ไม่พบไอเทมดรอป");
                }

                // 🌟 สิ่งสำคัญ: เปลี่ยน Flag เป็น true เพื่อเปิดใช้งานเมนูหลังสู้จบ!
                this.battleEnded = true;

            } else if (player.isDead()) {
                System.out.println("\n☠️ คุณถูก [" + monster.getName() + "] สังหาร...");
                System.out.println("Kafra ได้ช่วยเหลือคุณพากลับมาที่เมือง Prontera");
                player.healFull();
                manager.changeState(new TownState(manager));
            }
        }
    }
}