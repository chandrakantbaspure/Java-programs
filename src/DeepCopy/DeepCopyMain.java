package DeepCopy;

import DeepCopy.Address;
import DeepCopy.Employee;
public class DeepCopyMain {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address address = new Address("Pune", "Maharashtra");
        Employee emp = new Employee("Chandrakant", 25, address);
        System.out.println("==============Before copying=============");
        System.out.println(emp);
        Employee emp2 = (Employee)emp.clone();
        emp2.getAddress().setCity("Mumbai");
        System.out.println("==============After copying=============");

        System.out.println(emp);
        System.out.println(emp2);

        System.out.println("================hashcode==================");
        System.out.println("emp hashcode:  "+emp.hashCode());
        System.out.println("emp2 hashcode: "+emp2.hashCode());
    }
}
