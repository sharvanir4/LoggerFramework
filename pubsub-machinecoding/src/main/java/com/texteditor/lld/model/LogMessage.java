package com.texteditor.lld.model;

import com.texteditor.lld.constants.LogLevel;

import java.time.Instant;
import java.util.Collections;
import java.util.Map;

public class LogMessage {
    //has fields: timestamp, log level enum, message content string and a map of metadata key value pairs, both strings
    private final Instant timestamp;
    private final LogLevel logLevel;
    private final String messageContent;
    private final Map<String, String> metadata;

    //constructor to init the fields
    public LogMessage(Instant timestamp, LogLevel logLevel, String messageContent, Map<String, String> metadata) {
        this.timestamp = timestamp;
        this.logLevel = logLevel;
        this.messageContent = messageContent;
        //if metadata is null, initialize it to an empty map to avoid null pointer exceptions
        if (metadata == null) {
            this.metadata = Collections.emptyMap();
        } else {
            this.metadata = metadata;
        }
    }

    //getters for the fields
    public Instant getTimestamp() {
        return timestamp;
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    //a toString method to return a string representation of the log message, including all fields
    @Override
    public String toString() {
        return "LogMessage{" +
                "timestamp=" + timestamp +
                ", logLevel=" + logLevel +
                ", messageContent='" + messageContent + '\'' +
                ", metadata=" + metadata +
                '}';
    }
}
