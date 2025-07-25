package ShallowCopy;
public class ShallowCopyMain {
    public static void main(String[] args){
        //Shallow Copy
        System.out.println("=======Before Shallow Copy======");
      Address address = new Address("Pune", "Maharashtra");
      Employee emp = new Employee("Chandrakant", 25, address);
      System.out.println(emp);
      Employee emp2 = emp;
      emp2.getAddress().setCity("Mumbai");
      System.out.println();
      System.out.println("=======After Shallow Copy======");
      System.out.println(emp);
      System.out.println(emp2);

      System.out.println("================hashcode==================");
      System.out.println("emp hashcode:  "+emp.hashCode());
      System.out.println("emp2 hashcode: "+emp2.hashCode());
    }
}
