package _27283.q3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Entity {
    protected int id;
    protected String createdDate;
    protected String updatedDate;

    public Entity() {
        this.createdDate = getCurrentDateTime();
        this.updatedDate = getCurrentDateTime();
    }

    public boolean setId(int id) {
        if (id > 0) {
            this.id = id;
            this.updatedDate = getCurrentDateTime();
            return true;
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    private String getCurrentDateTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}