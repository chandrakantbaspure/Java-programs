package singletonPattern;

import java.io.Serial;
import java.io.Serializable;

public class Singleton implements Serializable,Cloneable {
    private static Singleton instance;
    private Singleton(){
        if(instance!= null){
            throw new RuntimeException("Use getInstance() method to create instance of Singleton class.");
        }
    }
    public static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }
    public Object readResolve() {
        return instance;
    }

    public Object clone() {
      return instance;
    }
}
