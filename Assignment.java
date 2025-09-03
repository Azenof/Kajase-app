import java.io.Serializable;

public class Assignment implements Serializable {
    private int id;
    private int choreId;
    private int workerId;
    private String status;
    
    public Assignment(int id, int choreId, int workerId, String status) {
        this.id = id;
        this.choreId = choreId;
        this.workerId = workerId;
        this.status = status;
    }
    
    public int getId() { return id; }
    public int getChoreId() { return choreId; }
    public int getWorkerId() { return workerId; }
    public String getStatus() { return status; }
}