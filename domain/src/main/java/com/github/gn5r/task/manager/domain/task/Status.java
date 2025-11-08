package com.github.gn5r.task.manager.domain.task;

import java.util.List;

public enum Status {

    NOT_STARTED("未対応"),
    IN_PROGRESS("処理中"),
    COMPLETED("完了"),
    ON_HOLD("保留"),
    CANCELLED("キャンセル");

    private final String displayName;

    private Status(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Status displayNameOf(String displayName) {
        if (displayName == null) {
            return null;
        }
        return Status.toList().stream()
                .filter(s -> s.getDisplayName().equals(displayName))
                .findFirst()
                .orElse(null);
    }

    public static List<Status> toList() {
        return List.of(values());
    }
}
