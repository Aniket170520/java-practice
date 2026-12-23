package designpattern.creational.abstractfactory.factory.electric;

import designpattern.creational.abstractfactory.Bike;

public class ElectricBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Electric bike");
    }
}
