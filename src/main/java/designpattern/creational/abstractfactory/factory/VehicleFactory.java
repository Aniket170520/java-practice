package designpattern.creational.abstractfactory.factory;

import designpattern.creational.abstractfactory.Bike;
import designpattern.creational.abstractfactory.Car;

public interface VehicleFactory {
    Car createCar();
    Bike createBike();
}
