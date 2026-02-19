package com.texteditor.lld;

import com.texteditor.lld.constants.LogLevel;

import java.time.Instant;
import java.util.concurrent.ExecutorService;
import com.texteditor.lld.model.LogMessage;

public class LoggingDemo {
    public static void main(String[] args) throws InterruptedException {
        LogFormatter formatter = new PlainTextLogFormatter();
        Appender consoleAppender = new ConsoleAppender(formatter);

        // Create two loggers, each with its own executor
        Logger serviceLogger = new Logger("ServiceLogger", LogLevel.DEBUG);
        Logger controllerLogger = new Logger("ControllerLogger", LogLevel.DEBUG);

        // Both loggers write to the same console appender
        serviceLogger.addAppender(consoleAppender);
        controllerLogger.addAppender(consoleAppender);

        // Simulate multiple threads logging to each logger
        Runnable serviceTask = () -> {
            for (int i = 1; i <= 5; i++) {
                serviceLogger.debug("Service debug " + i);
                serviceLogger.info("Service info " + i);
            }
        };

        Runnable controllerTask = () -> {
            for (int i = 1; i <= 5; i++) {
                controllerLogger.warn("Controller warn " + i);
                controllerLogger.error("Controller error " + i);
            }
        };

        Thread t1 = new Thread(serviceTask);
        Thread t2 = new Thread(controllerTask);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // Flush and shutdown loggers
        serviceLogger.flushAppenders();
        controllerLogger.flushAppenders();
        Thread.sleep(5000);

        serviceLogger.shutdown();
        controllerLogger.shutdown();
    }
}