package AbstractDesignPattern;
public class AbstractDesignPatternMain {
    public static void main(String[] args){

        ProfessionAbstractFactory professionAbstractFactory = new ProfessionFactory();
        Profession profession = professionAbstractFactory.getProfession("Teacher");
        System.out.println(profession.getProfession());

    }
}
