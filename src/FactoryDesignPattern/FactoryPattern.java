package FactoryDesignPattern;
public class FactoryPattern {

    public static void main(String[] args){

        Shape circle = ShapeFactory.getShape("circle");
        circle.draw();

        Shape rectangle = ShapeFactory.getShape("rectangle");
        rectangle.draw();

        Shape triangle = ShapeFactory.getShape("triangle");
        triangle.draw();
    }
}
