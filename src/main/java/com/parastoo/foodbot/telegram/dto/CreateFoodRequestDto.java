package com.parastoo.foodbot.telegram.dto;

public class CreateFoodRequestDto {

    private String code;
    private String name;
    private Boolean active; // optional

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
