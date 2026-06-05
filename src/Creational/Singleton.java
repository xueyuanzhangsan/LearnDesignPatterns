package Creational;

/**

 * Singleton Pattern
 * 单例模式：保证一个类只有一个实例
 */
public class Singleton {

    // private constructor to prevent external instantiation
    // 私有构造方法，防止外部 new
    private Singleton() {}

    // volatile ensures visibility and prevents instruction reordering
    // volatile 保证可见性，防止指令重排
    private static volatile Singleton instance;

    public static Singleton getInstance() {
        // Double-checked locking
        // 双重检查锁
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

