// Character.java (Base Class)
package com.ragnarok.cli.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Character {
    protected String name;
    protected int level;
    protected int hp;
    protected int maxHp;
    protected int str;

    public Character(String name, int level, int maxHp, int str) {
        this.name = name;
        this.level = level;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.str = str;
    }

    // Business Logic ที่ไม่ใช่ Getter/Setter ให้คงไว้เหมือนเดิม
    public boolean isDead() {
        return hp <= 0;
    }

    public void takeDamage(int damage) {
        this.hp = Math.max(0, this.hp - damage);
    }

    public void healFull() {
        this.hp = this.maxHp;
    }

    public void heal(int amount) {
        // ใช้ Math.min เพื่อป้องกันไม่ให้เลือดทะลุหลอด (Max HP)
        this.hp = Math.min(this.maxHp, this.hp + amount);
        System.out.println("💚 ฟื้นฟู HP " + amount + " หน่วย! (HP: " + this.hp + "/" + this.maxHp + ")");
    }
}