package depInversion;

public class Admin implements Notification {
    @Override
    public void send() {
        System.out.println("Admin send");
    }
}