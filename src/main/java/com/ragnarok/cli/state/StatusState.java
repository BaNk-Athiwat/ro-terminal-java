package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;

import java.util.Scanner;

public class StatusState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;

    public StatusState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("📊 STATUS MENU - แต้มที่เหลือ: " + player.getStatusPoint());
        System.out.println("======================================");
        System.out.println("[1] STR : " + player.getStr() + " + (" + (player.getTotalStr() - player.getStr()) + ")");
        System.out.println("[2] AGI : " + player.getAgi() + " + (" + (player.getTotalAgi() - player.getAgi()) + ")");
        System.out.println("[3] VIT : " + player.getVit() + " + (" + (player.getTotalVit() - player.getVit()) + ")");
        System.out.println(
                "[4] INT : " + player.getIntStat() + " + (" + (player.getTotalInt() - player.getIntStat()) + ")");
        System.out.println("[5] DEX : " + player.getDex() + " + (" + (player.getTotalDex() - player.getDex()) + ")");
        System.out.println("[6] LUK : " + player.getLuk() + " + (" + (player.getTotalLuk() - player.getLuk()) + ")");
        System.out.println("--------------------------------------");
        System.out.println("[0] 🔙 กลับเมือง Prontera");

        if (player.getStatusPoint() > 0) {
            System.out.print("เลือกสเตตัสที่ต้องการอัป (1-6) หรือ 0 เพื่อกลับ: ");
        } else {
            System.out.print("ไม่มีแต้มเหลือแล้ว กด 0 เพื่อกลับ: ");
        }
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        if (input.equals("0")) {
            manager.changeState(new TownState(manager));
            return;
        }

        if (player.getStatusPoint() <= 0) {
            System.out.println("\n⚠️ คุณไม่มี Status Point เหลือแล้ว!");
            return;
        }

        // ลอจิกการหักแต้มและเพิ่มสเตตัส (ใช้อัตรา 1 แต้ม = 1 สเตตัส
        // เพื่อความง่ายในเวอร์ชันนี้)
        switch (input) {
            case "1":
                player.setStr(player.getStr() + 1);
                break;
            case "2":
                player.setAgi(player.getAgi() + 1);
                break;
            case "3":
                player.setVit(player.getVit() + 1);
                // 🌟 Bonus: อัป VIT แล้ว Max HP เพิ่มขึ้นทันที!
                player.setMaxHp(player.getMaxHp() + 5);
                player.setHp(player.getHp() + 5);
                break;
            case "4":
                player.setIntStat(player.getIntStat() + 1);
                // 🌟 อัป 1 INT จะได้ Max SP เพิ่ม 5 หน่วยทันที
                player.setMaxSp(player.getMaxSp() + 5);
                player.setSp(player.getSp() + 5);
                break;
            case "5":
                player.setDex(player.getDex() + 1);
                break;
            case "6":
                player.setLuk(player.getLuk() + 1);
                break;
            default:
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
                return; // จบการทำงานรอบนี้ถ้าพิมพ์ผิด จะได้ไม่โดนหักแต้ม
        }

        // หักแต้ม
        player.setStatusPoint(player.getStatusPoint() - 1);
        System.out.println("\n✨ อัปเกรดสเตตัสสำเร็จ!");
    }

    @Override
    public void update() {
    }
}