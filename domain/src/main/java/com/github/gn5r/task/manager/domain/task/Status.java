package com.github.gn5r.task.manager.domain.task;

import java.util.List;

public enum Status implements LabeledEnum {

    NOT_STARTED("未対応"),
    IN_PROGRESS("処理中"),
    COMPLETED("完了"),
    ON_HOLD("保留"),
    CANCELLED("キャンセル");

    private final String label;

    private Status(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    public static Status labelOf(String label) {
        if (label == null) {
            return null;
        }
        return Status.toList().stream()
                .filter(s -> s.getLabel().equals(label))
                .findFirst()
                .orElse(null);
    }

    public static List<Status> toList() {
        return List.of(values());
    }
}
