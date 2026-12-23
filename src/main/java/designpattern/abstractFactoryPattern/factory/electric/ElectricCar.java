package designpattern.abstractFactoryPattern.factory.electric;

import designpattern.abstractFactoryPattern.Car;

public class ElectricCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Electric Car");
    }
}
