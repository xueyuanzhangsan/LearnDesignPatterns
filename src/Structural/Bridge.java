package Structural;
/**

 * Bridge Pattern
 * 桥接模式：将抽象与实现分离，使它们可以独立变化
 *
 * Decouples abstraction from implementation so that both can vary independently.
 * 将两个独立变化的维度拆分，通过组合建立关联关系。
 *
 * Key Idea:
 * * Use composition instead of inheritance
 * * 用组合代替继承，避免类爆炸
 *
 * Purpose:
 * * Separate different dimensions of change (e.g., Shape and Color)
 * * 拆分多个变化维度（如形状与颜色）
 *
 * Benefit:
 * * Improves flexibility and scalability
 * * 提高系统扩展性，避免大量子类
 */

public class Bridge {

    public static void main(String[] args) {
        Shape s1 = new Circle(new Red());
        Shape s2 = new Square(new Blue());

        s1.draw(); // Red Circle
        s2.draw(); // Blue Square
    }

}

/**
 * Color interface
 * 颜色接口（实现维度）
 */
interface Color {
    String getColor();
}

class Red implements Color {
    public String getColor() {
        return "Red";
    }
}

class Blue implements Color {
    public String getColor() {
        return "Blue";
    }
}

/**
 * Shape (Abstraction)
 * 抽象类：形状
 */
abstract class Shape {

    // Bridge（桥）——关键！！！
    // 持有另一个维度
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    abstract void draw();
}
/**
 * Circle
 * 圆形
 */
class Circle extends Shape {

    public Circle(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println(color.getColor() + " Circle");
    }
}
/**
 * Square
 * 方形
 */
class Square extends Shape {

    public Square(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println(color.getColor() + " Square");
    }
}
/**

 * Bridge Pattern - Key Understanding Summary
 * 桥接模式核心理解总结
 *
 * ================================
 * 1. Problem（问题）
 * ================================
 * Why not just use a single class with fields like:
 * 为什么不直接用一个类，用字段表示：
 *
 * ```
 class Shape {
 ```
 * ```
 String color;
 ```
 * ```
 String type;
 ```
 * ```
 }
 ```
 *
 * This seems simpler and avoids creating multiple classes.
 * 这样更简单，也避免创建多个类。
 *
 *
 * ================================
 * 2. Reason（原因）
 * ================================
 * The simple field-based approach only models "data",
 * but cannot handle different behaviors without conditional logic.
 * 简单字段方式只能表达“数据”，无法优雅处理“行为差异”。
 *
 * It often leads to:
 * 容易导致：
 *
 * ```
 if (color.equals("red")) { ... }
 ```
 * ```
 else if (color.equals("blue")) { ... }
 ```
 *
 * This causes tight coupling and poor scalability.
 * 造成强耦合，扩展困难。
 *
 *
 * ================================
 * 3. Bridge Solution（桥接模式解决方案）
 * ================================
 * Bridge separates different dimensions into independent abstractions:
 * 桥接模式将不同维度拆分为独立抽象：
 *
 * ```
 Shape  ←→  Color
 ```
 *
 * And connects them via composition instead of inheritance.
 * 通过“组合”而不是“继承”建立关系。
 *
 * This allows behavior to vary independently.
 * 从而实现行为的独立扩展。
 *
 *
 * ================================
 * 4. Summary（总结）
 * ================================
 * * Fields → suitable for simple data representation
 * 字段方式适用于简单数据场景
 *
 * * Bridge → suitable for complex behavior variation
 * 桥接模式适用于行为变化复杂的场景
 *
 * Key takeaway:
 * 核心结论：
 *
 * Bridge is not about reducing classes,
 * but about decoupling behavior to improve scalability.
 *
 * 桥接模式的目的不是减少类，
 * 而是解耦行为，提高扩展性。
 */
