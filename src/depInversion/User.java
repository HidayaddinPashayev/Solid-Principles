package depInversion;
public class User implements Notification{
    @Override
    public void send() {
        System.out.println("User send");
    }
}