package designpattern.abstractFactoryPattern.factory;

import designpattern.abstractFactoryPattern.Bike;
import designpattern.abstractFactoryPattern.Car;
import designpattern.abstractFactoryPattern.factory.petrol.PetrolBike;
import designpattern.abstractFactoryPattern.factory.petrol.PetrolCar;

public class PetrolFactory implements VehicleFactory{
    @Override
    public Car createCar() {
        return new PetrolCar();
    }

    @Override
    public Bike createBike() {
        return new PetrolBike();
    }
}
