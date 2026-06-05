package Creational;

/**

 * Abstract Factory Demo
 * 抽象工厂模式示例：创建“一整套相关对象”（Phone + Laptop）
 */
public class AbstractFactory {
    public static void main(String[] args) {
        // Create a specific factory (Apple ecosystem)
        // 创建一个具体工厂（苹果生态）
        Factory factory = new AppleFactory();

        // Create related products from the same factory
        // 从同一个工厂创建“一整套产品”
        Phone phone = factory.createPhone();
        Laptop laptop = factory.createLaptop();

        // 👉 保证：phone 和 laptop 是“同一品牌体系”
        // Ensures both objects belong to the same product family
    }
}

/**

 * Product interface: Phone
 * 产品接口：手机
 */
interface Phone {
    void call();
}

/**

 * Product interface: Laptop
 * 产品接口：笔记本
 */
interface Laptop {
    void code();
}

/**

 * Concrete product: Apple Phone
 * 具体产品：苹果手机
 */
class ApplePhone implements Phone {
    public void call() {
        System.out.println("Apple Phone calling...");
    }
}

/**

 * Concrete product: Apple Laptop
 * 具体产品：苹果笔记本
 */
class AppleLaptop implements Laptop {
    public void code() {
        System.out.println("Apple Laptop coding...");
    }
}

/**

 * Abstract Factory Interface
 * 抽象工厂接口：定义“创建一整套产品”的能力
 */
interface Factory {

    // Create Phone
    // 创建手机
    Phone createPhone();

    // Create Laptop
    // 创建笔记本
    Laptop createLaptop();
}

/**

 * Concrete Factory: AppleFactory
 * 具体工厂：负责生产“苹果全家桶”
 */
class AppleFactory implements Factory {

    // Create Apple Phone
    // 生产苹果手机
    public Phone createPhone() {
        return new ApplePhone();
    }

    // Create Apple Laptop
    // 生产苹果笔记本
    public Laptop createLaptop() {
        return new AppleLaptop();
    }
}
