public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public void displayInfo() {
        System.out.println("Rectangle informations :");
        System.out.println("Length: " + length);
        System.out.println("width: " + width);
        System.out.println("area: " + calculateArea());
    }

    public static void main(String[] args){
        Rectangle rect = new Rectangle(5.0 , 3.0);
        rect.displayInfo();
    }

}
