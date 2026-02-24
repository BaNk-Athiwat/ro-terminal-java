package com.ragnarok.cli.factory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragnarok.cli.model.JobClass;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class JobFactory {
    private static final Map<String, JobClass> JOB_DATABASE = new HashMap<>();

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = JobFactory.class.getResourceAsStream("/jobs.json");
            List<JobClass> jobs = mapper.readValue(is, new TypeReference<List<JobClass>>() {
            });

            for (JobClass job : jobs) {
                JOB_DATABASE.put(job.getId(), job);
            }
            System.out.println("✅ Loaded Jobs Database successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to load jobs.json");
            e.printStackTrace();
        }
    }

    public static JobClass getJob(String id) {
        return JOB_DATABASE.get(id);
    }

    // ดึงอาชีพทั้งหมดมาโชว์ในหน้าจอเปลี่ยนอาชีพ (ยกเว้น Novice)
    public static List<JobClass> getAvailableClass1Jobs() {
        List<JobClass> class1Jobs = new ArrayList<>();
        for (JobClass job : JOB_DATABASE.values()) {
            if (!job.getId().equals("NOVICE")) {
                class1Jobs.add(job);
            }
        }
        return class1Jobs;
    }
}