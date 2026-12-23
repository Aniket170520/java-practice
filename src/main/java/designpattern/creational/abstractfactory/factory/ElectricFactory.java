package designpattern.creational.abstractfactory.factory;

import designpattern.creational.abstractfactory.Bike;
import designpattern.creational.abstractfactory.Car;
import designpattern.creational.abstractfactory.factory.electric.ElectricBike;
import designpattern.creational.abstractfactory.factory.electric.ElectricCar;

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
