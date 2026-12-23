package designpattern.abstractfactorypattern.factory;

import designpattern.abstractfactorypattern.Bike;
import designpattern.abstractfactorypattern.Car;
import designpattern.abstractfactorypattern.factory.electric.ElectricBike;
import designpattern.abstractfactorypattern.factory.electric.ElectricCar;

public class ElectricFactory implements VehicleFactory{
    @Override
    public Car createCar() {
        return new ElectricCar();
    }

    @Override
    public Bike createBike() {
        return new ElectricBike();
    }
}
