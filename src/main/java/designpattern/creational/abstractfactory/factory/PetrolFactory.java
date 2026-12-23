package designpattern.creational.abstractfactory.factory;

import designpattern.creational.abstractfactory.Bike;
import designpattern.creational.abstractfactory.Car;
import designpattern.creational.abstractfactory.factory.petrol.PetrolBike;
import designpattern.creational.abstractfactory.factory.petrol.PetrolCar;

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
