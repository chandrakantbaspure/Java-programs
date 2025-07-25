package Generic_Java_Programs;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "chandrakant";
        String[] strArray = str.split("");
        for (int i = 0; i < strArray.length;i++)
            for (int j = i + 1; j < strArray.length; j++) {
                if (strArray[i].equals(strArray[j])) {
                    System.out.println("First repeated character is: " + strArray[i]);
                    return;
                }
            }
    }
}

