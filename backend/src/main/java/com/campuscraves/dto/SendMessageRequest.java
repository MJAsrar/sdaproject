package com.campuscraves.dto;

public class SendMessageRequest {
    public Integer senderID;
    public String senderType;
    public String messageText;

    public SendMessageRequest() {}

    public SendMessageRequest(Integer senderID, String senderType, String messageText) {
        this.senderID = senderID;
        this.senderType = senderType;
        this.messageText = messageText;
    }
}

