package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.service.SaveLoadService;

import java.util.Scanner;

public class TownState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;

    public TownState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        // ดึงข้อมูลผู้เล่นปัจจุบันจาก Context
        this.player = GameContext.getInstance().getCurrentPlayer();
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("🏰 ยินดีต้อนรับสู่เมือง Prontera 🏰");
        System.out.println(player.getJobClass().getName() + ": " + player.getName() +
                " | LV: " + player.getLevel() + " (" + player.getExp() + "/" + player.getMaxExp()
                + ") | Zeny: "
                + player.getZeny() + "z");
        System.out.println("HP: " + player.getHp() + "/" + player.getMaxHp() + " | SP: " + player.getSp() + "/"
                + player.getMaxSp());
        System.out.println("======================================");
        System.out.println("[1] 🛏️ ไปคุยกับ Kafra (ฟื้นฟู HP)");
        System.out.println("[2] ⚔️ ออกไปต่อสู้ที่ Field (World Map)");
        System.out.println("[3] 🎒 เปิดกระเป๋า (Inventory)");
        System.out.println("[4] 🏪 ไปร้านค้า (Item Shop)");
        System.out.println("[5] 📊 อัปสเตตัส (Status Menu) [แต้มคงเหลือ: " + player.getStatusPoint() + "]");
        System.out.println("[6] 🏛️ สมาคมเปลี่ยนอาชีพ (ต้องการ LV 10)");
        System.out.println("[7] 💾 บันทึกเกม (Save Game)"); // 🌟 เพิ่มปุ่มเซฟ
        System.out.println("[8] ❌ กลับสู่หน้าหลัก (Main Menu)"); // 🌟 เลื่อนปุ่มออก และเปลี่ยนเป็นกลับหน้าหลัก
        System.out.print("เลือกคำสั่งของคุณ (1-8): ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        switch (input) {
            case "1":
                System.out.println("\n[Kafra]: ยินดีต้อนรับค่ะ ฟื้นฟูบาดแผลเรียบร้อยแล้ว!");
                player.healFull();
                break;
            case "2":
                // 🌟 เปลี่ยน State ไปที่ MapSelectionState แทน BattleState
                System.out.println("\nเปิดแผนที่โลก...");
                manager.changeState(new MapSelectionState(manager));
                break;
            case "3":
                // 🌟 ลอจิกเปิดกระเป๋า
                System.out.println("\n--- 🎒 กระเป๋าของฉัน ---");
                if (player.getInventory().isEmpty()) {
                    System.out.println("กระเป๋าว่างเปล่า ไม่มีไอเทมเลย");
                } else {
                    player.getInventory().forEach((item, amount) -> {
                        System.out.println("- " + item + " : " + amount + " ea");
                    });
                }
                System.out.println("-----------------------");
                break;
            case "4":
                System.out.println("\nเดินเข้าร้านค้า...");
                manager.changeState(new ShopState(manager)); // 🌟 สลับฉากไปร้านค้า
                break;
            case "5":
                System.out.println("\nเปิดหน้าจอ Status...");
                manager.changeState(new StatusState(manager)); // 🌟 สลับไปหน้า Status
                break;
            case "6":
                System.out.println("\nเดินเข้าสมาคมเปลี่ยนอาชีพ...");
                manager.changeState(new JobChangeState(manager));
                break;
            case "7":
                SaveLoadService.saveGame(player); // 🌟 สั่งเซฟเกม
                break;
            case "8":
                System.out.println("\n[Kafra]: เดินทางกลับสู่หน้าหลัก...");
                manager.changeState(new TitleState(manager)); // 🌟 สลับกลับไปหน้า Title แทนการปิดโปรแกรม
                break;
            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง กรุณาเลือก 1-5");
        }
    }

    @Override
    public void update() {
        // ในเมืองยังไม่มี Logic ที่ต้องอัปเดตแบบ Real-time เราจะปล่อยว่างไว้ก่อน
    }
}