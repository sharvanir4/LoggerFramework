package com.texteditor.lld;

import com.texteditor.lld.model.LogMessage;

import java.io.PrintWriter;

public class FileAppender implements Appender {

    //a field to store a reference to the log formatter
    private final LogFormatter logFormatter;
    //a field to store a file path
    private final String filePath;
    //a print writer field
    private PrintWriter printWriter;

    //constructor to init both
    public FileAppender(LogFormatter logFormatter, String filePath) {
        this.logFormatter = logFormatter;
        this.filePath = filePath;
        //initialize the print writer to write to the specified file path, appending to the file if it already exists
        try {
            this.printWriter = new PrintWriter(new java.io.FileWriter(filePath, true));
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void append(LogMessage logMessage) {
        //format the log message using the log formatter and write it to the specified file using the print writer
        String formattedMessage = logFormatter.format(logMessage);
        printWriter.println(formattedMessage);
    }

    @Override
    public void flush() {
        //flush the print writer to ensure all log messages are written to the file
        printWriter.flush();
    }

    @Override
    public void close() {
        //closes the file appender by closing theprint writer
        printWriter.close();
    }
}
