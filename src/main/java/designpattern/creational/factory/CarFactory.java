package designpattern.creational.factory;

public class CarFactory {
    public static Car getCar(String carType){
        return switch (carType.toLowerCase()) {
            case "suv" -> new SUV();
            case "sedan" -> new Sedan();
            case "ev" -> new EV();
            case null, default -> throw new RuntimeException("Type not supported");
        };
    }

//    Car car = CarFactory.getCar("EV");
//    car.assemble();
}
