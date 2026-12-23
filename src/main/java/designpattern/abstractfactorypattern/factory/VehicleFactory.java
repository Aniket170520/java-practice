package designpattern.abstractfactorypattern.factory;

import designpattern.abstractfactorypattern.Bike;
import designpattern.abstractfactorypattern.Car;

public interface VehicleFactory {
    Car createCar();
    Bike createBike();
}
