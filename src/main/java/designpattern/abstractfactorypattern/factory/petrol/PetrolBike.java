package designpattern.abstractfactorypattern.factory.petrol;

import designpattern.abstractfactorypattern.Bike;

public class PetrolBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Petrol bike");
    }
}
