package Structural;
/**
 * Decorator Pattern
 * 装饰器模式：在不修改原对象的情况下动态增强功能
 *
 * Dynamically add behavior to objects without modifying the original class.
 */
public class Decorator {

    public static void main(String[] args) {
        BasicCoffee basicCoffee = new BasicCoffee();
        MilkDecorator milkDecorator = new MilkDecorator(basicCoffee);
        System.out.println(milkDecorator.get());
    }

}

interface Coffee {
    String get();
}

/**
 * Concrete Component
 * 基础对象
 */
class BasicCoffee implements Coffee {
    public String get() {
        return "Coffee";
    }
}

/**
 * Decorator
 * 装饰器：增强功能
 */
class MilkDecorator implements Coffee {

    // Wrap original object
    // 包装原对象
    private Coffee coffee;

    public MilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String get() {
        // Add new behavior
        // 关键：在原逻辑基础上增强
        return coffee.get() + " + Milk";
    }
}
