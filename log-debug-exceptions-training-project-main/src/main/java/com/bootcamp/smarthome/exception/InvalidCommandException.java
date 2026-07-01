package com.bootcamp.smarthome.exception;

public class InvalidCommandException extends HomeAutomationException{
    public InvalidCommandException(String command) {
        super("Invalid command: " + command);
    }
}
