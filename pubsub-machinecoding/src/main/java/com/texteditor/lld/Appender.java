package com.texteditor.lld;

import com.texteditor.lld.model.LogMessage;

public interface Appender {
    //has a method to take in a log message LogMessage and write it to the appropriate destination (e.g., console, file, etc.)
    void append(LogMessage logMessage);
    //a method called flush which returns nothing
    void flush();
    //similarly, a method called close
    void close();
}
