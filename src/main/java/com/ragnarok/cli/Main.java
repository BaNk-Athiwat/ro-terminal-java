package com.ragnarok.cli;

import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.state.LoadingState;

public class Main {
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("    🌟 ยินดีต้อนรับสู่ Terminal Ragnarok 🌟    ");
        System.out.println("======================================");

        // 1. สร้าง Engine (เครื่องเกม)
        GameManager engine = new GameManager();

        // 2. กำหนด State เริ่มต้นให้เป็น LoadingState
        engine.changeState(new LoadingState(engine));

        // 3. เริ่มรัน Game Loop
        engine.gameLoop();

        System.out.println("\nขอบคุณที่เข้ามาเล่น! ไว้พบกันใหม่");
    }
}