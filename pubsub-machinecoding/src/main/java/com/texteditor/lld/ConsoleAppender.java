package com.texteditor.lld;

import com.texteditor.lld.model.LogMessage;

public class ConsoleAppender implements Appender {

    //a field to store a reference to the log formatter
    private final LogFormatter logFormatter;

    //constructor to initialize the log formatter
    public ConsoleAppender(LogFormatter logFormatter) {
        this.logFormatter = logFormatter;
    }

    @Override
    public void append(LogMessage logMessage) {
        //format the log message using the log formatter and print it to the console
        String formattedMessage = logFormatter.format(logMessage);
        System.out.println(formattedMessage);
    }

    @Override
    public void flush() {
        //dummy here
    }

    @Override
    public void close() {
        //dummy here
    }

}
