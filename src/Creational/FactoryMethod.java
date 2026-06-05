package Creational;

/**

 * Factory Method Pattern
 * 工厂方法：由子类决定创建哪个对象
 */
public class FactoryMethod{

    public static void main(String[] args) {
        Car car = CarFactory.createCar("BMW");
        System.out.println(car.getClass().getName());
        car.drive();
    }

}

interface Car {
    void drive();
}

class BMW implements Car {
    public void drive() {
        System.out.println("Driving BMW");
    }
}

class Audi implements Car {
    public void drive() {
        System.out.println("Driving Audi");
    }
}

// Factory
// 工厂类
class CarFactory {
    public static Car createCar(String type) {
        if ("BMW".equals(type)) {
            return new BMW();
        } else if ("Audi".equals(type)) {
            return new Audi();
        }
        throw new IllegalArgumentException("Unknown type");
    }
}
