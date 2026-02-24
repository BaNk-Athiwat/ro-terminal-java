package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameManager;

public class LoadingState implements GameState {
    private final GameManager manager;
    private boolean isLoaded = false;
    private int total = 100;
    private int barLength = 30;

    public LoadingState(GameManager manager) {
        this.manager = manager;
    }

    @Override
    public void render() {
        System.out.println("\nกำลังเชื่อมต่อเข้าสู่เซิร์ฟเวอร์...");

        for (int i = 0; i <= this.total; i++) {

            int progress = (i * this.barLength) / this.total;
            StringBuilder bar = new StringBuilder();
            bar.append("[");

            // จำลองหลอด Loading Bar
            for (int j = 0; j < this.barLength; j++) {
                if (j < progress) {
                    bar.append("█");
                } else {
                    bar.append("░");
                }
            }
            bar.append("] ");
            bar.append(i).append("%");
            System.out.print("\r" + bar.toString());
            try {
                Thread.sleep(30); // หน่วงเวลา 0.1 วินาทีต่อ 1 บล็อก
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println(" Done!");

        try {
            Thread.sleep(500); // พักสายตาให้ผู้เล่นเห็นคำว่า 100% แป๊บนึง
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void handleInput() {
        // หน้าโหลดเกมไม่ต้องรอรับ Input จากผู้เล่น เราข้ามไปได้เลย
        this.isLoaded = true;
    }

    @Override
    public void update() {
        if (isLoaded) {
            // โหลดเสร็จแล้ว ให้เด้งไปหน้า TitleState (Main Menu)
            manager.changeState(new TitleState(manager));
        }
    }
}