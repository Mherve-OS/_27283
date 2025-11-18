package _27283.q4;

import java.util.Date;

public class Entity {
    private int id;
    private Date createdDate;
    private Date updatedDate;

    public Entity(int id, Date createdDate, Date updatedDate) {
        setId(id);
        setCreatedDate(createdDate);
        setUpdatedDate(updatedDate);
    }


    public int getId() {
        return id;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public Date getUpdatedDate() {
        return updatedDate;
    }


    public void setId(int id) {
        if (id <= 0) {
            System.out.println("ID must be greater than 0.");
        }
        this.id = id;
    }
    public void setCreatedDate(Date createdDate) {
        if (createdDate == null) {
            System.out.println("Created date cannot be null.");
        }
        this.createdDate = createdDate;
    }
    public void setUpdatedDate(Date updatedDate) {
        if (updatedDate == null) {
            System.out.println("Updated date cannot be null.");
        }
        this.updatedDate = updatedDate;
    }
}
