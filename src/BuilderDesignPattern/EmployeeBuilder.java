package BuilderDesignPattern;
public class EmployeeBuilder {

     String name;
     String phoneNumber;

    public EmployeeBuilder setName(String name) {
        this.name = name;
        return this;
    }
    public EmployeeBuilder setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public Employee build() {
        return new Employee(this);

    }
}
