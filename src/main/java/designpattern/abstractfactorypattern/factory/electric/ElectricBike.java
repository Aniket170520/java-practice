package designpattern.abstractfactorypattern.factory.electric;

import designpattern.abstractfactorypattern.Bike;

public class ElectricBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Electric bike");
    }
}
