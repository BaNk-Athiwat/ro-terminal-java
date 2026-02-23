package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.factory.MapFactory;
import com.ragnarok.cli.model.GameMap;
import com.ragnarok.cli.model.Player;

import java.util.List;
import java.util.Scanner;

public class MapSelectionState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;
    private final List<GameMap> availableMaps;

    public MapSelectionState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
        // 🌟 ดึงข้อมูลแผนที่ทั้งหมดจาก JSON ผ่าน Factory
        this.availableMaps = MapFactory.getAllMaps();
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("🗺️ World Map - เลือกสถานที่ผจญภัย (เลเวลของคุณ: " + player.getLevel() + ")");
        System.out.println("======================================");

        int menuIndex = 1;
        for (GameMap map : availableMaps) {
            // เช็กเงื่อนไขเลเวลเพื่อแสดงสัญลักษณ์ให้ผู้เล่นเห็นชัดเจน
            String levelReq = player.getLevel() >= map.getMinLevel() ? "✅" : "❌ (ต้องการ LV " + map.getMinLevel() + ")";
            System.out.println("[" + menuIndex + "] 🌲 " + map.getName() + " " + levelReq);
            menuIndex++;
        }

        System.out.println("[" + menuIndex + "] 🔙 กลับเมือง Prontera");
        System.out.print("เลือกสถานที่ (1-" + menuIndex + "): ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();
        int choice;

        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("\n⚠️ กรุณาพิมพ์ตัวเลขเท่านั้น");
            return;
        }

        int exitMenuIndex = availableMaps.size() + 1;

        if (choice == exitMenuIndex) {
            System.out.println("\nกำลังเดินกลับเมือง...");
            manager.changeState(new TownState(manager));
        } else if (choice >= 1 && choice < exitMenuIndex) {
            GameMap selectedMap = availableMaps.get(choice - 1);

            // 🌟 Authorization Logic: ตรวจสอบสิทธิ์เข้าแผนที่
            if (player.getLevel() >= selectedMap.getMinLevel()) {
                System.out.println("\nวาร์ปไปยัง [" + selectedMap.getName() + "]...");

                // 🌟 ส่งข้อมูลแผนที่ที่เลือก ทะลุไปให้ BattleState นำไปใช้ต่อ!
                manager.changeState(new BattleState(manager, selectedMap));
            } else {
                System.out.println("\n⚠️ เลเวลของคุณยังไม่ถึงเกณฑ์ที่จะเข้าแผนที่นี้ได้!");
            }
        } else {
            System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
        }
    }

    @Override
    public void update() {
    }
}