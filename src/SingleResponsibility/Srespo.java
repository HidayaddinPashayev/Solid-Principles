package SingleResponsibility;

public class Srespo{
    public static class BadResponsiblity {
        public void print() {
            System.out.println("This method about print");
        }
        public void calculate(double a, double b) {
            System.out.println("This method about calculate");
        }
        public void manage(){
            System.out.println("This method about manage");
        }
    }
    public static class Calculator{
        public void add(double a, double b) {
            System.out.println("This class and method about add");
        }
    }
    public static class Manager{
        public void manage() {
            System.out.println("This method about manage");
        }
    }
}