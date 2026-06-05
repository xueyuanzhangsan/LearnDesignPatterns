package Creational;
/**

 * PrototypeDemo
 *
 * Demonstrates the Prototype Pattern using object cloning.
 * 演示原型模式，通过 clone() 实现对象复制。
 *
 * Key idea:
 * * Create new objects by copying existing ones instead of using new
 * * 通过复制已有对象创建新对象，而不是直接 new
 *
 * Note:
 * * Default clone() performs shallow copy (references are shared)
 * * 默认 clone() 是浅拷贝（引用共享，需要注意）
 */

public class Prototype {
    /**

     * Shallow Copy（浅拷贝）:
     * * Copies the object itself, but shares references
     * * 复制对象本身，但引用共享
     * * Changing a referenced field affects all copies
     * * 修改引用类型会影响所有对象（坑）
     *
     * Deep Copy（深拷贝）:
     * * Copies both object and its referenced objects
     * * 对象和引用都会复制
     * * Each object is independent
     * * 数据完全独立，更安全
     */

    public static void main(String[] args) {
        User u1 = new User("张三", 18);
        // Create new object by cloning
        // 通过复制创建新对象
        User u2 = u1.clone();

        System.out.println(u1 == u2); // false（不同对象）
        System.out.println(u1.name.equals(u2.name)); // true（内容一样）
    }
}

class User implements Cloneable {

    String name;
    int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Clone method
    // 克隆方法（核心）
    @Override
    protected User clone() {
        try {
            return (User) super.clone(); // 浅拷贝
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
