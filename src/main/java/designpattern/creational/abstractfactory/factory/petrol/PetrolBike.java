package designpattern.creational.abstractfactory.factory.petrol;

import designpattern.creational.abstractfactory.Bike;

public class PetrolBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Petrol bike");
    }
}
