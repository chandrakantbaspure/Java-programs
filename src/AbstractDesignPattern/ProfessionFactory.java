package AbstractDesignPattern;
public class ProfessionFactory extends ProfessionAbstractFactory{
    public Profession getProfession(String professionName) {
      if(professionName.equals("Student")) {
            return new Student();
        }
        else if(professionName.equals("Doctor")) {
            return new Doctor();
        }
        else if(professionName.equals("Teacher")) {
            return new Teacher();
        }
        else {
            return null;
        }
    }
}