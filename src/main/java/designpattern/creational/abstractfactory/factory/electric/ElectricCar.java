package designpattern.creational.abstractfactory.factory.electric;

import designpattern.creational.abstractfactory.Car;

public class ElectricCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Electric Car");
    }
}
