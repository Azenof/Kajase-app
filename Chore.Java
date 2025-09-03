import java.io.Serializable;

public class Chore implements Serializable {
    private int id;
    private String title;
    private double payment;
    
    public Chore(int id, String title, double payment) {
        this.id = id;
        this.title = title;
        this.payment = payment;
    }
    
    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getPayment() { return payment; }
}