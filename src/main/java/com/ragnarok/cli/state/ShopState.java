package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.model.Player;
import com.ragnarok.cli.model.Item;
import com.ragnarok.cli.factory.ItemFactory;

import java.util.Scanner;
import java.util.Map;
import java.util.Iterator;
import java.util.List;

public class ShopState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;

    // 🌟 เก็บ List ของสินค้าที่จะขายในรอบนี้
    private List<Item> availableItems;

    public ShopState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
    }

    @Override
    public void render() {
        // ดึงรายการสินค้าทั้งหมดจาก Factory
        availableItems = ItemFactory.getShopItems();

        System.out.println("\n======================================");
        System.out.println("🏪 ร้านค้า Item Shop (Zeny: " + player.getZeny() + "z)");
        System.out.println("อาวุธที่ใส่: " + player.getEquippedWeapon() + " (STR +" + player.getWeaponStr() + ")");
        System.out.println("======================================");
        System.out.println("[1] 💰 ขายขยะทั้งหมดในกระเป๋า");

        // 🌟 วนลูปสร้างเมนูซื้อของอัตโนมัติ
        int menuIndex = 2; // เริ่มที่เมนูหมายเลข 2
        for (Item item : availableItems) {
            String effectDesc = "WEAPON".equals(item.getType()) ? "เพิ่ม STR +" : "ฟื้นฟู HP ";
            System.out.println("[" + menuIndex + "] 🛒 ซื้อ " + item.getName() + " (ราคา: " + item.getPrice() + "z) - "
                    + effectDesc + item.getEffectValue());
            menuIndex++;
        }

        // เมนูสุดท้ายคือปุ่มออก
        System.out.println("[" + menuIndex + "] 🚪 ออกจากร้านค้า (กลับเมือง)");
        System.out.print("เลือกคำสั่ง (1-" + menuIndex + "): ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();
        int choice;

        // กันผู้เล่นพิมพ์ตัวอักษรมั่วๆ
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("\n⚠️ กรุณาพิมพ์ตัวเลขเท่านั้น");
            return;
        }

        int exitMenuIndex = availableItems.size() + 2; // คำนวณหาปุ่มออก

        if (choice == 1) {
            sellJunk();
        } else if (choice == exitMenuIndex) {
            System.out.println("\n[พ่อค้า]: ขอบคุณที่อุดหนุน โอกาสหน้าเชิญใหม่!");
            manager.changeState(new TownState(manager));
        } else if (choice >= 2 && choice < exitMenuIndex) {
            // 🌟 ผู้เล่นเลือกซื้อไอเทม (แปลงตัวเลขเมนูกลับไปเป็น Index ของ List)
            Item selectedItem = availableItems.get(choice - 2);

            if ("WEAPON".equals(selectedItem.getType())) {
                buyWeapon(selectedItem.getName(), selectedItem.getPrice(), selectedItem.getEffectValue());
            } else {
                buyItem(selectedItem.getName(), selectedItem.getPrice());
            }
        } else {
            System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
        }
    }

    @Override
    public void update() {
    }

    // --- Business Logic (sellJunk, buyItem, buyWeapon ใช้เหมือนเดิม 100%) ---
    private void sellJunk() {
        int totalEarnings = 0;
        Map<String, Integer> inv = player.getInventory();

        Iterator<Map.Entry<String, Integer>> iterator = inv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            String itemName = entry.getKey();
            Item itemData = ItemFactory.getItem(itemName);

            if (itemData != null && "JUNK".equals(itemData.getType())) {
                totalEarnings += entry.getValue() * itemData.getPrice();
                iterator.remove();
            }
        }
        if (totalEarnings > 0) {
            player.setZeny(player.getZeny() + totalEarnings);
            System.out.println("\n💰 ขายขยะทั้งหมดได้เงินมา " + totalEarnings + " Zeny!");
        } else {
            System.out.println("\n🤷 [พ่อค้า]: นายไม่มีของป่ามาขายเลยนะ!");
        }
    }

    private void buyItem(String itemName, int price) {
        if (player.getZeny() >= price) {
            player.setZeny(player.getZeny() - price);
            player.obtainItem(itemName, 1);
            System.out.println("\n🛒 ซื้อ [" + itemName + "] สำเร็จ! (เงินเหลือ: " + player.getZeny() + "z)");
        } else {
            System.out.println("\n💸 [พ่อค้า]: เงินไม่พอ! ขาดอีก " + (price - player.getZeny()) + " Zeny");
        }
    }

    private void buyWeapon(String weaponName, int price, int bonusStr) {
        if (player.getZeny() >= price) {
            player.setZeny(player.getZeny() - price);
            player.equipWeapon(weaponName, bonusStr);
            System.out.println("\n🛒 ซื้ออาวุธสำเร็จ! (เงินเหลือ: " + player.getZeny() + "z)");
        } else {
            System.out.println("\n💸 [พ่อค้า]: เงินไม่พอ! ขาดอีก " + (price - player.getZeny()) + " Zeny");
        }
    }
}