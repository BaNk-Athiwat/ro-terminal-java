package com.ragnarok.cli.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragnarok.cli.model.Player;

import java.io.File;

public class SaveLoadService {
    private static final String SAVE_FILE = "savegame.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    // 🌟 ระบบบันทึกเกม
    public static void saveGame(Player player) {
        try {
            // แปลง Player Object เป็น JSON แล้วเขียนลงไฟล์
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(SAVE_FILE), player);
            System.out.println("\n💾 บันทึกข้อมูลเกมสำเร็จ! (สร้างไฟล์: " + SAVE_FILE + " แล้ว)");
        } catch (Exception e) {
            System.out.println("\n❌ เกิดข้อผิดพลาดในการบันทึกเกม: " + e.getMessage());
        }
    }

    // 🌟 ระบบโหลดเกม
    public static Player loadGame() {
        try {
            File file = new File(SAVE_FILE);
            if (file.exists()) {
                // อ่านไฟล์ JSON แล้วปั้นกลับมาเป็น Player Object
                return mapper.readValue(file, Player.class);
            }
        } catch (Exception e) {
            System.out.println("\n❌ เกิดข้อผิดพลาดในการโหลดเกม เซฟอาจจะเสียหาย: " + e.getMessage());
        }
        return null; // ถ้าโหลดไม่สำเร็จหรือไม่มีไฟล์
    }

    // 🌟 เช็กว่ามีไฟล์เซฟเก่าอยู่ไหม (ใช้ตอนแสดงเมนู)
    public static boolean hasSaveFile() {
        return new File(SAVE_FILE).exists();
    }
}