# ⚔️ Ragnarok CLI Edition

> A lightweight, text-based RPG adventure inspired by Ragnarok Online. Built entirely in Java to run in your terminal.

โปรเจกต์เกม RPG บน Command Line ที่นำเอากลิ่นอายของ Ragnarok Online มาสร้างใหม่ด้วย Java โดยเน้นการออกแบบโครงสร้างโค้ดที่สะอาด (Clean Architecture) และยืดหยุ่น

## 🌟 Features (ฟีเจอร์หลัก)
* **Data-Driven Design:** ข้อมูลมอนสเตอร์, ไอเทม, แผนที่ และอาชีพ ถูกดึงมาจากไฟล์ JSON ทำให้ปรับสมดุลเกมได้โดยไม่ต้องแก้โค้ด
* **Classic RPG Stats:** ระบบสเตตัส 6 สาย (STR, AGI, VIT, INT, DEX, LUK) ที่มีผลกับการโจมตี, หลบหลีก, ป้องกัน และคริติคอลอย่างสมจริง
* **Job System & Skills:** เริ่มต้นจาก Novice สู่คลาสอาชีพหลักทั้ง 6 สาย พร้อมปลดล็อกสกิลกดใช้ประจำอาชีพ (เช่น Bash, Firebolt)
* **Shop System:** ระบบร้านค้าสำหรับซื้อขายไอเทมอุปโภคบริโภค เช่น ยาฟื้นฟู (Red/Blue Potion) และอาวุธ เพื่อเตรียมความพร้อมก่อนออกผจญภัย
* **Save / Load System:** บันทึกข้อมูลตัวละครและสเตตัสทั้งหมดลงไฟล์ JSON เพื่อกลับมาเล่นต่อได้เสมอ

## ⚙️ Prerequisites (สิ่งที่ต้องมี)
ก่อนรันโปรเจกต์ โปรดตรวจสอบให้แน่ใจว่าเครื่องของคุณติดตั้งสิ่งเหล่านี้แล้ว:
* **Java JDK 25**
* **Apache Maven**

## 🚀 How to Run (วิธีติดตั้งและรันเกม)

**1. Clone โปรเจกต์ลงมาที่เครื่อง:**
```bash

git clone https://github.com/BaNk-Athiwat/ro-terminal-java.git
cd ro-terminal-java
```

**2. Build ไฟล์ (มัดรวม Dependencies):**
```bash

mvn clean package
```

**3. รันเกม:**
```bash

java -jar target/ro-terminal-1.0-SNAPSHOT-jar-with-dependencies.jar
```

*(หมายเหตุ: แนะนำให้ใช้ Terminal ที่รองรับ UTF-8 เพื่อให้แสดงผลภาษาไทยและ Emoji ได้อย่างสมบูรณ์)*

---
## 📝 Disclaimer (ข้อสงวนสิทธิ์)
โปรเจกต์แฟนเมดนี้จัดทำขึ้นเพื่อการศึกษาและการจัดทำพอร์ตโฟลิโอ (Portfolio) โดยไม่มีจุดประสงค์ในเชิงพาณิชย์ใดๆ ทั้งสิ้น
