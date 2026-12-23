package designpattern.abstractFactoryPattern.factory.petrol;

import designpattern.abstractFactoryPattern.Bike;

public class PetrolBike implements Bike {
    @Override
    public void ride() {
        System.out.println("Riding Petrol bike");
    }
}
