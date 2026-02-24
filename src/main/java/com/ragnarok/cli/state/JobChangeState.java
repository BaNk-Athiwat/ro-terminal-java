package com.ragnarok.cli.state;

import com.ragnarok.cli.engine.GameContext;
import com.ragnarok.cli.engine.GameManager;
import com.ragnarok.cli.factory.JobFactory;
import com.ragnarok.cli.model.JobClass;
import com.ragnarok.cli.model.Player;

import java.util.List;
import java.util.Scanner;

public class JobChangeState implements GameState {
    private final GameManager manager;
    private final Scanner scanner;
    private final Player player;
    private final List<JobClass> availableJobs;

    public JobChangeState(GameManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
        this.player = GameContext.getInstance().getCurrentPlayer();
        this.availableJobs = JobFactory.getAvailableClass1Jobs();
    }

    @Override
    public void render() {
        System.out.println("\n======================================");
        System.out.println("🏛️ สมาคมเปลี่ยนอาชีพ (Job Change Guild)");
        System.out.println("======================================");

        if (!player.getJobClass().getId().equals("NOVICE")) {
            System.out.println(
                    "นายเปลี่ยนอาชีพเป็น " + player.getJobClass().getName() + " ไปแล้วนี่! กลับไปผจญภัยต่อเถอะ");
            System.out.println("[0] 🔙 กลับเมือง");
            System.out.print("เลือกคำสั่ง: ");
            return;
        }

        if (player.getLevel() < 10) {
            System.out.println("⚠️ เลเวลของนายยังไม่ถึง 10 นะ กลับไปฝึกฝนมาก่อนไอ้หนู!");
            System.out.println("[0] 🔙 กลับเมือง");
            System.out.print("เลือกคำสั่ง: ");
            return;
        }

        System.out.println("เลเวลถึงเกณฑ์แล้ว! เลือกเส้นทางนักรบของนายเลย:");
        int menuIndex = 1;
        for (JobClass job : availableJobs) {
            System.out.println("[" + menuIndex + "] " + job.getName() + " (โบนัส HP+" + job.getBonusHp() + " / SP+"
                    + job.getBonusSp() + ")");
            menuIndex++;
        }
        System.out.println("[0] 🔙 กลับเมือง");
        System.out.println("[" + menuIndex + "] 🔙 ขอคิดดูก่อน (กลับเมือง)");
        System.out.print("เลือกอาชีพที่ต้องการ (0-" + menuIndex + "): ");
    }

    @Override
    public void handleInput() {
        String input = scanner.nextLine();

        if (input.equals("0") || (!player.getJobClass().getId().equals("NOVICE") || player.getLevel() < 10)) {
            manager.changeState(new TownState(manager));
            return;
        }

        try {
            int choice = Integer.parseInt(input);
            int exitIndex = availableJobs.size() + 1;

            if (choice == exitIndex) {
                manager.changeState(new TownState(manager));
            } else if (choice >= 1 && choice < exitIndex) {
                // ทำการเปลี่ยนอาชีพ!
                JobClass selectedJob = availableJobs.get(choice - 1);
                player.changeJob(selectedJob);
                manager.changeState(new TownState(manager));
            } else {
                System.out.println("\n⚠️ คำสั่งไม่ถูกต้อง");
            }
        } catch (NumberFormatException e) {
            System.out.println("\n⚠️ กรุณาพิมพ์ตัวเลขเท่านั้น");
        }
    }

    @Override
    public void update() {
    }
}