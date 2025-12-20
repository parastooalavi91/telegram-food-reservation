اذpackage com.parastoo.foodbot.telegram.dto;

public class UpdateDto {
    private Long update_id;
    private MessageDto message;

    public Long getUpdate_id() {
        return update_id;
    }

    public void setUpdate_id(Long update_id) {
        this.update_id = update_id;
    }

    public MessageDto getMessage() {
        return message;
    }

    public void setMessage(MessageDto message) {
        this.message = message;
    }
}
