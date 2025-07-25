package PrototypePattern;
public class ProtoTypeMain {
    public static void main(String[] args){

        Circle circle = new Circle(10,"Red");
        System.out.println("Radius of circle is " + circle.getRadius()+ " and color of circle is " + circle.getColor());
        Circle circle1 = circle.clone();
        circle1.setRadius(20);
        circle1.setColor("Green");
        System.out.println("Radius of circle1 is " + circle1.getRadius()+ " and color of circle1 is " + circle1.getColor());
        System.out.println("Radius of circle is " + circle.getRadius()+ " and color of circle is " + circle.getColor());

    }
}
