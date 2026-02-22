package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;

import java.util.Scanner;

public class CharacterCreationState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private String playerName;

    public CharacterCreationState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.playerName = "";
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("       ✨ สร้างตัวละครใหม่ ✨       ");
        System.out.println("======================================");
        System.out.print("กรุณาตั้งชื่อตัวละครของคุณ (Novice): ");
    }

    @Override
    public void handleInput() {
        playerName = scanner.nextLine().trim(); // .trim() เพื่อตัดช่องว่างหน้า-หลังทิ้ง
    }

    @Override
    public void update() {
        // Defensive Programming: ตรวจสอบว่าผู้เล่นไม่ได้พิมพ์แค่ช่องว่างหรือกด Enter
        // ผ่านไปเฉยๆ
        if (playerName.isEmpty()) {
            System.out.println("⚠️ ชื่อตัวละครไม่สามารถเว้นว่างได้ กรุณาลองใหม่");
            return; // หยุดการทำงานรอบนี้ เพื่อให้ลูปวนกลับไป render() ใหม่
        }

        // 1. สร้างตัวละครใหม่
        Player newPlayer = new Player(playerName);

        // 2. เก็บเข้า Context (Global State)
        GameContext.getInstance().setCurrentPlayer(newPlayer);

        System.out.println("\nยินดีต้อนรับนักผจญภัย [" + playerName + "] เข้าสู่โลก Rune Midgard!");

        // 3. เปลี่ยน State ไปหน้าเมือง Prontera
        manager.changeState(new TownState(manager));
    }
}