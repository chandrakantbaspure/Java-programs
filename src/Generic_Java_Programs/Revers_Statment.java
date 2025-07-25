package Generic_Java_Programs;

public class Revers_Statment {
    public static void main(String[] args) {
        String program = "Hello World";
        for (int i = 0; i < program.length(); i++) {
            String rev = "";
            for (int j = program.length() - 1; j >= 0; j--) {
                rev = rev + program.charAt(j);
            }
            System.out.println(rev);
        }
    }
}
