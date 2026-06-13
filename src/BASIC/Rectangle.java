package BASIC;

public class Rectangle {
    private  int length;
    private int width;

    public Rectangle()
    {
        this.length = 1;
        this.width =1;

    }
    public Rectangle(int length , int width)
    {
        if(length == 0 || width == 0)
        {
            throw new IllegalArgumentException("invaild arguments!!");
        }
        this.length = length;
        this.width = width;
    }
    public Rectangle(Rectangle other)
    {
        this.length = other.length;;
        this.width = other.width;

    }
    public int calculateArea()
    {
        return length*width;
    }
    public int calculatePerimeter()
    {
        return 2*(length+width);
    }
    public void display() {
        System.out.println(
                "Length = " + length +
                        ", Width = " + width
        );
    }
}
