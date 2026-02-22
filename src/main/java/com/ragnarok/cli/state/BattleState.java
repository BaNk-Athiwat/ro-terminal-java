package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Monster;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.service.CombatService;

import java.util.Random;
import java.util.Scanner;

public class BattleState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;
    private final Monster monster;
    private final CombatService combatService;

    public BattleState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
        this.combatService = new CombatService(); // เรียกใช้ Service

        // เมื่อเข้าสู่ State นี้ ให้สุ่มมอนสเตอร์ขึ้นมา 1 ตัวทันที
        this.monster = spawnMonster();
        System.out.println("\n⚠️ อันตราย! คุณพบ [" + monster.getName() + "] ปรากฏตัวขึ้น!");
    }

    // ลอจิกการสุ่มมอนสเตอร์ (อนาคตสามารถแยกเป็น MonsterFactory ได้เพื่อความ
    // Scalable)
    private Monster spawnMonster() {
        Random rand = new Random();
        if (rand.nextBoolean()) {
            return new Monster("Poring", 1, 30, 2, 10); // name, level, hp, str, dropExp
        } else {
            return new Monster("Fabre", 2, 40, 3, 15);
        }
    }

    @Override
    public void render() {
        System.out.println("\n--- ⚔️ BATTLE PHASE ⚔️ ---");
        System.out.println("🧑 " + player.getName() + " | HP: " + player.getHp() + "/" + player.getMaxHp());
        System.out.println("👾 " + monster.getName() + " | HP: " + monster.getHp() + "/" + monster.getMaxHp());
        System.out.println("--------------------------");
        System.out.println("[1] 🗡️ โจมตี (Attack)");
        System.out.println("[2] 🏃 หนี (Flee)");
        System.out.print("เลือกการกระทำ: ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        switch (input) {
            case "1":
                // 1. ผู้เล่นโจมตีก่อน
                combatService.executeAttack(player, monster);

                // 2. ถ้ามอนสเตอร์ยังไม่ตาย ให้มันโจมตีสวนกลับ (Turn-based)
                if (!monster.isDead()) {
                    combatService.executeAttack(monster, player);
                }
                break;
            case "2":
                System.out.println("\n💨 คุณวิ่งหนีกลับเมืองอย่างสุดชีวิต!");
                manager.changeState(new TownState(manager)); // เปลี่ยนฉากกลับเมือง
                break;
            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
        }
    }

    @Override
    public void update() {
        // อัปเดตสถานะหลังจากการปะทะใน handleInput() จบลง
        if (monster.isDead()) {
            System.out.println("\n🎉 คุณเอาชนะ [" + monster.getName() + "] ได้!");

            // 🌟 แจก EXP ให้ผู้เล่น
            player.gainExp(monster.getDropExp());

            System.out.println("เดินทางกลับเมือง...");
            manager.changeState(new TownState(manager));

        } else if (player.isDead()) {
            System.out.println("\n💀 คุณถูก [" + monster.getName() + "] สังหาร...");
            System.out.println("ฟื้นคืนชีพที่เมือง (Kafra ช่วยชีวิตไว้)...");

            player.healFull(); // ชุบชีวิต
            manager.changeState(new TownState(manager));
        }
    }
}