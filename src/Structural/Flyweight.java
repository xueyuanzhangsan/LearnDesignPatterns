package Structural;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Pattern
 * 享元模式：通过共享对象减少内存使用
 *
 * Reduces memory usage by sharing common objects.
 * 通过复用相同对象来节省资源。
 */
class Flyweight {

    // Shared state
    // 共享状态
    private String key;

    public Flyweight(String key) {
        this.key = key;
    }

    public void show() {
        System.out.println("Flyweight: " + key);
    }
}

/**
 * Flyweight Factory
 * 享元工厂：负责缓存和复用对象
 */
class FlyweightFactory {

    private static final Map<String, Flyweight> map = new HashMap<>();

    public static Flyweight get(String key) {

        // If exists, reuse
        // 如果存在就复用
        if (!map.containsKey(key)) {
            map.put(key, new Flyweight(key));
        }

        return map.get(key);
    }
}
class Main {

    public static void main(String[] args) {

        Flyweight f1 = FlyweightFactory.get("A");
        Flyweight f2 = FlyweightFactory.get("A");

        System.out.println(f1 == f2); // true ✔（共享）
    }

}
