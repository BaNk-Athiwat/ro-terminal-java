package com.ragnarok.cli.state;

public interface GameState {

    void render(); // แสดงผลเมนู

    void handleInput(); // รับคำสั่งจากผู้เล่น

    void update(); // อัปเดตสถานะของเกม (ถ้ามี)
}
