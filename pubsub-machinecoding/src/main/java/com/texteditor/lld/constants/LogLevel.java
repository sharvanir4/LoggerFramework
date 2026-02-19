package com.texteditor.lld.constants;

public enum LogLevel {
    /**
     * Four constants: DEBUG, INFO, WARN, ERROR also associated with increasing numbers, starting with 1, in that order
     */
    DEBUG(1),
    INFO(2),
    WARN(3),
    ERROR(4);

    //a field to hold the numeric value of the log level
    private final int levelValue;

    //constructor to initialize the numeric value for each log level
    LogLevel(int levelValue) {
        this.levelValue = levelValue;
    }

    //a method to compare the current log level with another log level
    public boolean isGreaterThanOrEqual(LogLevel other) {
        return this.levelValue >= other.levelValue;
    }
}
