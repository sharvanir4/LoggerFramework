package com.texteditor.lld;

import com.texteditor.lld.model.LogMessage;

public class PlainTextLogFormatter implements LogFormatter {

    //a field DateTimeFormatter to format the timestamp of the log message in a human readable format, uses system timezone
    private static final java.time.format.DateTimeFormatter DATE_TIME_FORMATTER =
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    .withZone(java.time.ZoneId.systemDefault());

    @Override
    public String format(LogMessage logMessage) {
        //format the log message as a string in the format: [timestamp] [log level] message content {metadata key=value, ...}
        StringBuilder formattedMessage = new StringBuilder();
        formattedMessage.append("[")
                .append(DATE_TIME_FORMATTER.format(logMessage.getTimestamp()))
                .append("] ")
                .append("[")
                .append(logMessage.getLogLevel())
                .append("] ")
                .append(logMessage.getMessageContent());

        if (!logMessage.getMetadata().isEmpty()) {
            formattedMessage.append(" {");
            logMessage.getMetadata().forEach((key, value) ->
                formattedMessage.append(key).append("=").append(value).append(", ")
            );
            //remove the last comma and space
            formattedMessage.setLength(formattedMessage.length() - 2);
            formattedMessage.append("}");
        }

        return formattedMessage.toString();
    }
}
