package com.github.gn5r.task.manager.domain.task;

import java.util.List;

public enum Priority implements LabeledEnum {

    LOW("低"),
    MEDIUM("中"),
    HIGH("高"),
    URGENT("緊急");

    private final String label;

    private Priority(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    public static Priority labelOf(String label) {
        if (label == null) {
            return null;
        }
        return Priority.toList().stream()
                .filter(p -> p.getLabel().equals(label))
                .findFirst()
                .orElse(null);
    }

    public static List<Priority> toList() {
        return List.of(values());
    }
}
