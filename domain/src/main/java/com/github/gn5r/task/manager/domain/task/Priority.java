package com.github.gn5r.task.manager.domain.task;

import java.util.List;

public enum Priority {

    LOW("低"),
    MEDIUM("中"),
    HIGH("高"),
    URGENT("緊急");

    private final String displayName;

    private Priority(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Priority displayNameOf(String displayName) {
        if (displayName == null) {
            return null;
        }
        return Priority.toList().stream()
                .filter(p -> p.getDisplayName().equals(displayName))
                .findFirst()
                .orElse(null);
    }

    public static List<Priority> toList() {
        return List.of(values());
    }
}
