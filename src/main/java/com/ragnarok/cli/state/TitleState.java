package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.service.SaveLoadService;

import java.util.Scanner;

public class TitleState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;

    public TitleState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("      ⚔️ RAGNAROK CLI EDITION ⚔️      ");
        System.out.println("======================================");
        System.out.println("[1] ✨ เริ่มเกมใหม่ (New Game)");

        // ถ้ามีไฟล์เซฟ จะโชว์เมนูโหลดเกม
        if (SaveLoadService.hasSaveFile()) {
            System.out.println("[2] 💾 โหลดเกมเดิม (Continue)");
        }

        System.out.println("[3] ❌ ออกจากเกม (Exit)");
        System.out.print("เลือกคำสั่ง: ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        switch (input) {
            case "1":
                // 🌟 สลับไปหน้าจอสร้างตัวละครแทน!
                System.out.println("\n✨ กำลังเข้าสู่หน้าจอสร้างตัวละคร...");
                manager.changeState(new CharacterCreationState(manager));
                break;

            case "2":
                if (SaveLoadService.hasSaveFile()) {
                    Player loadedPlayer = SaveLoadService.loadGame();
                    if (loadedPlayer != null) {
                        GameContext.getInstance().setCurrentPlayer(loadedPlayer);
                        System.out.println("\n✅ โหลดข้อมูลสำเร็จ! ยินดีต้อนรับกลับมา, " + loadedPlayer.getName());
                        manager.changeState(new TownState(manager));
                    }
                } else {
                    System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
                }
                break;

            case "3":
                manager.quitGame();
                break;

            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
        }
    }

    @Override
    public void update() {
    }
}