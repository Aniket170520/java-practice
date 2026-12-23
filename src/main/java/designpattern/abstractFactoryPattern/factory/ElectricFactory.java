package designpattern.abstractFactoryPattern.factory;

import designpattern.abstractFactoryPattern.Bike;
import designpattern.abstractFactoryPattern.Car;
import designpattern.abstractFactoryPattern.factory.electric.ElectricBike;
import designpattern.abstractFactoryPattern.factory.electric.ElectricCar;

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
