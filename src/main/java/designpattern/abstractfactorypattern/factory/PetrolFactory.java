package designpattern.abstractfactorypattern.factory;

import designpattern.abstractfactorypattern.Bike;
import designpattern.abstractfactorypattern.Car;
import designpattern.abstractfactorypattern.factory.petrol.PetrolBike;
import designpattern.abstractfactorypattern.factory.petrol.PetrolCar;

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
