package BuilderDesignPattern;
public class BuilderPatternMain {
    public static void main(String[] args){

    Employee employee = new EmployeeBuilder().setName("Employ").build();
    System.out.println(employee);


    }
}
