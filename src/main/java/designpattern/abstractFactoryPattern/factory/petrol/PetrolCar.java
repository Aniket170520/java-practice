package designpattern.abstractFactoryPattern.factory.petrol;

import designpattern.abstractFactoryPattern.Car;

public class PetrolCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Petrol car");
    }
}
