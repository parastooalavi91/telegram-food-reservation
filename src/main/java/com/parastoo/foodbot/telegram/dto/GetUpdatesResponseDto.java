package com.parastoo.foodbot.telegram.dto;

import java.util.List;

public class GetUpdatesResponseDto {

    private boolean ok;
    private List<UpdateDto> result;

    public boolean isOk() {
        return ok;
    }

    public void setOk(boolean ok) {
        this.ok = ok;
    }

    public List<UpdateDto> getResult() {
        return result;
    }

    public void setResult(List<UpdateDto> result) {
        this.result = result;
    }
}
