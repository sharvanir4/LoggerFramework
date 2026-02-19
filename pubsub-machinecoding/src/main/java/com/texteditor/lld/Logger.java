package com.texteditor.lld;

import com.texteditor.lld.constants.LogLevel;
import com.texteditor.lld.model.LogMessage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

public class Logger {
    //has fields: id, log level, and a list of appenders
    private final String id;
    private LogLevel logLevel;
    private final List<Appender> appenders;

    //add a field of type executor service called executor
    private final ExecutorService executor;

    //constructor to initialize the fields
    public Logger(String id, LogLevel logLevel) {
        this.id = id;
        this.logLevel = logLevel;
        this.appenders = new CopyOnWriteArrayList<>();
        //initialize the executor service with a single thread executor that is a daemon
        this.executor = java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r);
            t.setDaemon(true);
            return t;
        });
    }

    //a method to set log level
    public void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    //a method to add an appender
    public synchronized void addAppender(Appender appender) {
        this.appenders.add(appender);
    }

    //a method to send a LogMessage to all appenders
    public void notifyAppenders(LogMessage logMessage) {
        executor.submit(() -> {
            //notify all appenders in the list of appenders by calling their append method with the log message
            for (Appender appender : appenders) {
                //call appender's append in a try catch loop
                try {
                    appender.append(logMessage);
                } catch (Exception e) {
                    //if an exception occurs, print the stack trace and continue to the next appender
                    e.printStackTrace();
                }
            }
        });
    }

    //add a shutdown method to shut the executor service down
    public void shutdown() {
        executor.shutdown();
    }

    //a method to flush all appenders
    public void flushAppenders() {
        for (Appender appender : appenders) {
            appender.flush();
        }
    }

    //a method to log a string message, input: string message, a log level and a map of metadata key value pairs
    public void log(String message, LogLevel logLevel) {
        //check if the log level of the message is greater than or equal to the logger's log level, if not, return without doing anything
        if (logLevel.ordinal() < this.logLevel.ordinal()) {
            return;
        }
        //create a log message object using the input parameters and the current timestamp
        LogMessage logMessage = new LogMessage(Instant.now(), logLevel, message, null);
        //send the log message to all appenders using the notifyAppenders method
        notifyAppenders(logMessage);
    }

    //a method to debug a log message
    public void debug(String message) {
        //call log with debug log level and this message
        log(message, LogLevel.DEBUG);
    }

    //a similar method to info
    public void info(String message) {
        log(message, LogLevel.INFO);
    }

    //similar method to warn
    public void warn(String message) {
        log(message, LogLevel.WARN);
    }

    //similar method to error
    public void error(String message) {
        log(message, LogLevel.ERROR);
    }
}
