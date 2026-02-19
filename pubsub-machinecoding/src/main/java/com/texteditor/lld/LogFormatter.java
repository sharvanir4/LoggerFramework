package com.texteditor.lld;

import com.texteditor.lld.model.LogMessage;

public interface LogFormatter {
    //a method to take in a log message and return a formatted string representation
    String format(LogMessage logMessage);
}
