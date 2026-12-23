package designpattern.creational;

import java.io.Serializable;

public class Singleton implements Serializable, Cloneable{

    //1. private static instance of the class
    private volatile static Singleton pattern;

    //2. private constructor to prevent instantiation of class
    private Singleton(){
        if (pattern != null){// prevents reflection attacks
            throw new IllegalArgumentException();
        }
    }

    //3. public static method to provide instance of the object
    public static Singleton getInstance(){
        if (pattern == null) {
            synchronized (Singleton.class){
                if (pattern == null) {
                    Singleton pattern = new Singleton();
                }
            }
        }
        return pattern;
    }

    //4. Create static methods
    public static void printInput(String input){
        System.out.println(input);
    }

    protected Object readResolve(){
        return getInstance();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {//prevents cloning of object
        throw new CloneNotSupportedException();
    }

//    Singleton singleton = Singleton.getInstance();
//        singleton.printInput("xyz");
}
