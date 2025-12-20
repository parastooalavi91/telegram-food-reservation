package com.parastoo.foodbot.telegram.dto;

public class MessageDto {
    private Long message_id;
    private String text;
    private ChatDto chat;
    private FromDto from;

    public Long getMessage_id() {
        return message_id;
    }

    public void setMessage_id(Long message_id) {
        this.message_id = message_id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public ChatDto getChat() {
        return chat;
    }

    public void setChat(ChatDto chat) {
        this.chat = chat;
    }

    public FromDto getFrom() {
        return from;
    }

    public void setFrom(FromDto from) {
        this.from = from;
    }
}
