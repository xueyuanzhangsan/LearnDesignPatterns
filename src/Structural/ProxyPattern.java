package Structural;
/**
 * Proxy Pattern
 * 代理模式：通过代理对象控制对真实对象的访问
 *
 * Provide a surrogate to control access to the real object.
 */
public class ProxyPattern {
    public static void main(String[] args) {
        Service service = new ProxyService();
        service.run();
    }
}

interface Service {
    void run();
}

/**
 * Real Subject
 * 真实对象
 */
class RealService implements Service {
    public void run() {
        System.out.println("Running...");
    }
}

/**
 * Proxy
 * 代理类：控制访问 + 增强逻辑
 */
class ProxyService implements Service {

    private RealService real = new RealService();

    @Override
    public void run() {

        // Before logic
        // 前置增强（日志/权限等）
        System.out.println("Before");

        // Delegate call
        // 调用真实对象
        real.run();

        // After logic
        // 后置增强
        System.out.println("After");
    }
}