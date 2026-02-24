package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.factory.MonsterFactory;
import com.ragnarok.cli.model.GameMap;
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

    public BattleState(GameManager manager, GameMap currentMap) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
        this.combatService = new CombatService(); // เรียกใช้ Service

        this.monster = MonsterFactory.spawnMonsterFromMap(currentMap);
        System.out.println("\n⚠️ อันตราย! คุณพบ [" + monster.getName() + "] ปรากฏตัวขึ้น!");
    }

    @Override
    public void render() {
        System.out.println("\n--- ⚔️ BATTLE PHASE ⚔️ ---");
        System.out.println("🧑 " + player.getName() + " | HP: " + player.getHp() + "/" + player.getMaxHp() + " | SP: "
                + player.getSp() + "/" + player.getMaxSp());
        System.out.println("👾 " + monster.getName() + " | HP: " + monster.getHp() + "/" + monster.getMaxHp());
        System.out.println("--------------------------");
        System.out.println("[1] 🗡️ โจมตี (Attack)");
        System.out.println("[2] 🏃 หนี (Flee)");

        int redPotionCount = player.getInventory().getOrDefault("Red Potion", 0);
        int bluePotionCount = player.getInventory().getOrDefault("Blue Potion", 0);

        System.out.println("[3] 🧪 ใช้ Red Potion (มี: " + redPotionCount + " ขวด)");
        // 🌟 เพิ่มปุ่มใหม่ 2 ปุ่ม
        System.out.println("[4] 💙 ใช้ Blue Potion (มี: " + bluePotionCount + " ขวด) - ฟื้นฟู 30 SP");
        System.out.println("[5] 💥 ใช้สกิล Bash (ใช้ 10 SP) - ดาเมจรุนแรงและแม่นยำ 100%");
        System.out.print("เลือกการกระทำ: ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        switch (input) {
            case "1":
                combatService.executeAttack(player, monster);
                if (!monster.isDead()) {
                    combatService.executeAttack(monster, player);
                }
                break;
            case "2":
                System.out.println("\n💨 คุณวิ่งหนีกลับเมืองอย่างสุดชีวิต!");
                manager.changeState(new TownState(manager));
                break;
            case "3":
                // 🌟 ลอจิกการใช้ Red Potion
                if (player.hasItem("Red Potion", 1)) {
                    System.out.println("\n🧪 คุณดื่ม Red Potion!");
                    player.consumeItem("Red Potion", 1);
                    player.heal(50); // ฮีล 50 เลือด

                    // เมื่อเราเสียเทิร์นกินยา มอนสเตอร์จะได้โจมตีฟรี 1 ครั้ง!
                    if (!monster.isDead()) {
                        System.out.println("⚠️ มอนสเตอร์ฉวยโอกาสโจมตีตอนคุณกำลังกินยา!");
                        combatService.executeAttack(monster, player);
                    }
                } else {
                    // ถ้ากดยาแต่ไม่มีของ เราจะไม่ให้เสียเทิร์น (แฟร์กับผู้เล่น)
                    System.out.println("\n❌ คุณไม่มี Red Potion ในกระเป๋าเลย! (ไม่เสียเทิร์น)");
                }
                break;
            case "4": // 🌟 ลอจิกกิน Blue Potion
                if (player.hasItem("Blue Potion", 1)) {
                    System.out.println("\n💙 คุณดื่ม Blue Potion!");
                    player.consumeItem("Blue Potion", 1);
                    player.healSp(30); // ฟื้นฟู 30 SP

                    if (!monster.isDead()) {
                        System.out.println("⚠️ มอนสเตอร์ฉวยโอกาสโจมตีตอนคุณกำลังกินยา!");
                        combatService.executeAttack(monster, player);
                    }
                } else {
                    System.out.println("\n❌ คุณไม่มี Blue Potion ในกระเป๋าเลย! (ไม่เสียเทิร์น)");
                }
                break;

            case "5": // 🌟 ลอจิกกดใช้สกิล Bash
                // เช็กว่ามี SP พอไหม (consumeSp จะหัก SP ให้เลยถ้ามีพอ)
                if (player.consumeSp(10)) {
                    combatService.executeSkill(player, monster, "Bash");

                    // มอนสเตอร์สวนกลับถ้ายังไม่ตาย
                    if (!monster.isDead()) {
                        combatService.executeAttack(monster, player);
                    }
                } else {
                    // ถ้า SP ไม่พอ จะไม่เสียเทิร์น
                    System.out.println("\n❌ SP ของคุณไม่พอสำหรับการใช้สกิล Bash! (ต้องการ 10 SP)");
                }
                break;
            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
        }
    }

    @Override
    public void update() {
        // อัปเดตสถานะหลังจากการปะทะใน handleInput() จบลง
        if (monster.isDead()) {
            System.out.println("\n💀 คุณเอาชนะ [" + monster.getName() + "] ได้!");
            player.gainExp(monster.getDropExp());

            // --- ลอจิกสุ่มดรอปไอเทม (RNG) ---
            double roll = Math.random(); // สุ่มเลข 0.0 ถึง 1.0
            if (roll <= monster.getDropChance()) {
                player.obtainItem(monster.getDropItem(), 1);
            } else {
                System.out.println("💨 ไม่พบไอเทมดรอปจากมอนสเตอร์ตัวนี้");
            }
            // -----------------------------

            System.out.println("\nเดินทางกลับเมือง...");
            manager.changeState(new TownState(manager));

        } else if (player.isDead()) {
            System.out.println("\n💀 คุณถูก [" + monster.getName() + "] สังหาร...");
            System.out.println("ฟื้นคืนชีพที่เมือง (Kafra ช่วยชีวิตไว้)...");

            player.healFull(); // ชุบชีวิต
            manager.changeState(new TownState(manager));
        }
    }
}