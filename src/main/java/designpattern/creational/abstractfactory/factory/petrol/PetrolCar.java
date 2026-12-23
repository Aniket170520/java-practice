package designpattern.creational.abstractfactory.factory.petrol;

import designpattern.creational.abstractfactory.Car;

public class PetrolCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Petrol car");
    }
}
