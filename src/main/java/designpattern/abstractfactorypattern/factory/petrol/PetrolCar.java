package designpattern.abstractfactorypattern.factory.petrol;

import designpattern.abstractfactorypattern.Car;

public class PetrolCar implements Car {
    @Override
    public void drive() {
        System.out.println("Riding Petrol car");
    }
}
