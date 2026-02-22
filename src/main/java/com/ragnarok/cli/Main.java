package com.ragnarok.cli;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.state.TownState;

public class Main {
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("    🌟 ยินดีต้อนรับสู่ Terminal Ragnarok 🌟    ");
        System.out.println("======================================");

        // 1. สร้าง Session ผู้เล่นและเก็บไว้ใน GameContext
        Player newPlayer = new Player("KafraBoy");
        GameContext.getInstance().setCurrentPlayer(newPlayer);

        // 2. สร้าง Engine (เกิดมาเป็นตัวเปล่าๆ ก่อน)
        GameManager engine = new GameManager();

        // 3. สร้าง TownState โดยส่ง engine เข้าไป แล้วสั่งให้ engine เปลี่ยนมาใช้ State
        // นี้
        TownState town = new TownState(engine);
        engine.changeState(town);

        // 4. เริ่มรัน Game Loop
        engine.gameLoop();

        System.out.println("ขอบคุณที่เข้ามาเล่น! ไว้พบกันใหม่");
    }
}