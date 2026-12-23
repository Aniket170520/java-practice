package designpattern.abstractFactoryPattern.factory;

import designpattern.abstractFactoryPattern.Bike;
import designpattern.abstractFactoryPattern.Car;

public interface VehicleFactory {
    Car createCar();
    Bike createBike();
}
