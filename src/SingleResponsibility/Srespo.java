package SingleResponsibility;

public class Srespo{
    public static class BadResponsiblity {
        public void print() {
            System.out.println("This method about is printing");
        }
        public void calculate(double a, double b) {
            System.out.println("This method is about calculation");
        }
        public void manage(){
            System.out.println("This method is about managing");
        }
    }
    public static class Calculator{
        public void add(double a, double b) {
            System.out.println("This class and this method are about addition");
        }
    }
    public static class Manager{
        public void manage() {
            System.out.println("This method is about managing");
        }
    }
}