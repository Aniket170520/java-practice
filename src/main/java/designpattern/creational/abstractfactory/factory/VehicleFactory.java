package designpattern.creational.abstractfactory.factory;

import designpattern.creational.abstractfactory.Bike;
import designpattern.creational.abstractfactory.Car;

public interface VehicleFactory {
    Car createCar();
    Bike createBike();

//    VehicleFactory vehicleFactory = new PetrolFactory();
//    Bike bike = vehicleFactory.createBike();
//        bike.ride();
}
