package designpattern.behavioural.observer;

public class Subscriber implements Observer{
    private String name;

    @Override
    public void update(String message) {
        System.out.println(name + "  -> " + message);
    }

    public Subscriber(String name) {
        this.name = name;
    }
}
