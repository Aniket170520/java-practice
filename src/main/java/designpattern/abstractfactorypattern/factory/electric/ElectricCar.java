package designpattern.abstractfactorypattern.factory.electric;

import designpattern.abstractfactorypattern.Car;

public class ElectricCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Electric Car");
    }
}
