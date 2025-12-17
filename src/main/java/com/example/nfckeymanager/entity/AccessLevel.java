package com.example.nfckeymanager.entity;

public enum AccessLevel {

    STUDENT(1),
    HEADMAN(2),
    TEACHER(3),
    TECH_SPECIALIST(4);

    private final int level;

    AccessLevel(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean canAccess(AccessLevel required) {
        return this.level >= required.level;
    }
}
