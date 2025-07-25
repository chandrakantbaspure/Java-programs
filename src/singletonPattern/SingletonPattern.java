package singletonPattern;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class SingletonPattern {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException, ClassNotFoundException {


        /*
        This is using reflection to access the private constructor of the Singleton class.
         */

        System.out.println("========================Using Reflection==================");
        try {
            Singleton s1 = Singleton.getInstance();
            System.out.println(s1.hashCode());
            Constructor<Singleton> constructor= Singleton.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            Singleton s3 = constructor.newInstance();
            System.out.println(s3.hashCode());
        }catch (Exception e){
            System.out.println("Reflection failed.");
        }

        System.out.println("========================Using Serialization==================");
       Singleton s4 = Singleton.getInstance();
       ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("singleton.ser"));
       oos.writeObject(s4);
       oos.close();
       System.out.println(s4.hashCode());
       ObjectInputStream ois = new ObjectInputStream(new FileInputStream("singleton.ser"));
       Singleton s5 = (Singleton) ois.readObject();
       ois.close();
       System.out.println(s5.hashCode());
        System.out.println("========================Using Clone==================");
        Singleton s6 = Singleton.getInstance();
        Singleton s7 = (Singleton) s6.clone();
        System.out.println(s7.hashCode());
        Singleton s8 = Singleton.getInstance();
        Singleton s9 = (Singleton) s8.clone();
        System.out.println(s9.hashCode());

    }
}
