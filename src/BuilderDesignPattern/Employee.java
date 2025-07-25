package BuilderDesignPattern;
public class Employee {
    private final String name;
    private final String phoneNumber;

  public Employee(EmployeeBuilder employeeBuilder) {
        this.name = employeeBuilder.name;
        this.phoneNumber = employeeBuilder.phoneNumber;
        }



    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }



    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
