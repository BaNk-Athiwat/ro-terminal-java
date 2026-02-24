package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;

import java.util.Scanner;

public class CharacterCreationState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;

    public CharacterCreationState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("🌟 สร้างตัวละครใหม่ (Character Creation) 🌟");
        System.out.println("======================================");
        System.out.print("โปรดตั้งชื่อนักผจญภัยของคุณ (หรือกด Enter เพื่อใช้ชื่อ Noob): ");
    }

    @Override
    public void handleInput() {
        String name = scanner.nextLine();

        // ถ้าผู้เล่นไม่ยอมพิมพ์ชื่อ ให้ใช้ชื่อเริ่มต้น
        if (name.trim().isEmpty()) {
            name = "Noob";
        }

        System.out.println("\nยินดีต้อนรับสู่โลก Rune Midgard, [" + name + "]!");

        // 🌟 สร้าง Player ใหม่ และบันทึกลง Context
        Player newPlayer = new Player(name);
        GameContext.getInstance().setCurrentPlayer(newPlayer);

        // 🌟 ส่งผู้เล่นเข้าสู่เมือง Prontera
        manager.changeState(new TownState(manager));
    }

    @Override
    public void update() {
    }
}