package com.dbizz.taskmanager.entity;

public enum Priority {
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH"),
    URGENT("URGENT");

    private final String priority;

    Priority(String priority) {
        this.priority = priority;
    }

    public String getPriority() {
        return priority;
    }

    public static Priority fromString(String priority) throws IllegalArgumentException{
        for (Priority p : Priority.values()) {
            if (p.getPriority().equalsIgnoreCase(priority)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Invalid priority : " + priority);
    }

    public String toString() {
        return this.priority;
    }
}
