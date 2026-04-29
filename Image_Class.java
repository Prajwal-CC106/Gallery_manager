import java.util.Date;

public class Image {
    private String name;
    private double size; // in KB or MB
    private Date date;

    // Constructor
    public Image(String name, double size, Date date) {
        this.name = name;
        this.size = size;
        this.date = date;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getSize() {
        return size;
    }

    public Date getDate() {
        return date;
    }

    // Display method
    public void display() {
        System.out.println("Name: " + name +
                ", Size: " + size +
                " KB, Date: " + date);
    }
}