package designpattern.abstractFactoryPattern.factory.electric;

import designpattern.abstractFactoryPattern.Bike;

public class ElectricBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Electric bike");
    }
}
