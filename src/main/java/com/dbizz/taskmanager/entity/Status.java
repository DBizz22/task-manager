package com.dbizz.taskmanager.entity;

public enum Status {
    TODO("TODO"),
    IN_PROGRESS("IN_PROGRESS"),
    COMPLETED("COMPLETED"),
    CANCELLED("CANCELLED");

    private final String status;

    Status(String status) {
        this.status=status;
    }

    public String getStatus() {
        return status;
    }

    public static Status fromString(String status) throws IllegalArgumentException{
        for (Status ts : Status.values()) {
            if (ts.status.equalsIgnoreCase(status)) {
                return ts;
            }
        }
        throw new IllegalArgumentException("Invalid Status : " + status);
    }

    public String toString() {
        return this.status;
    }
}
