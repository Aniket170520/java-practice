package designpattern.creational;

public class Prototype implements Cloneable {//creates new objects by cloning existing once
    private String name;
    private int age;

    public Prototype(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public Prototype clone() {
        try {
            return (Prototype) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError(e);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Prototype{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                '}';
    }

//    Prototype prototype1 = new Prototype("aniket", 30);
//    Prototype prototype2 = prototype1.clone();
//        prototype2.setName("rahul");
//        System.out.println(prototype1);
//        System.out.println(prototype2);
}
