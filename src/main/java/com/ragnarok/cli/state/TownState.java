package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;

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
        System.out.println("ผู้เล่น: " + player.getName() + " | LV: " + player.getLevel());
        System.out.println("HP: " + player.getHp() + "/" + player.getMaxHp());
        System.out.println("======================================");
        System.out.println("[1] 🛏️ ไปคุยกับ Kafra (ฟื้นฟู HP)");
        System.out.println("[2] ⚔️ ออกไปต่อสู้ที่ Field (หน้าเมือง)");
        System.out.println("[3] ❌ ออกจากเกม");
        System.out.print("เลือกคำสั่งของคุณ (1-3): ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        switch (input) {
            case "1":
                System.out.println("\n[Kafra]: ยินดีต้อนรับค่ะ เราได้ฟื้นฟูบาดแผลให้คุณเรียบร้อยแล้ว!");
                player.healFull();
                break;
            case "2":
                System.out.println("\nกำลังเดินทางไปสู่ Field...");
                manager.changeState(new BattleState(manager));
                break;
            case "3":
                System.out.println("\n[Kafra]: ไว้พบกันใหม่นะคะ!");
                manager.quitGame();
                break;
            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง กรุณาเลือก 1-3");
        }
    }

    @Override
    public void update() {
        // ในเมืองยังไม่มี Logic ที่ต้องอัปเดตแบบ Real-time เราจะปล่อยว่างไว้ก่อน
    }
}