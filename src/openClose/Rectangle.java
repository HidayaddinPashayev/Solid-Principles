package openClose;

public class Rectangle implements Shape{
    public Integer width;
    public Integer height;

    @Override
    public double area() {
        return width * height;
    }
}