package Structural;

/**
 * Facade Pattern
 * 外观模式：提供统一接口，简化复杂子系统的调用
 *
 * Provide a simplified interface to a complex subsystem.
 * 为复杂系统提供一个简单入口。
 */
public class FacadePattern {
    public static void main(String[] args) {
        ComputerFacade computer = new ComputerFacade();
        computer.start();
    }
}

class CPU {
    void start() {
        System.out.println("CPU start");
    }
}

class Memory {
    void load() {
        System.out.println("Memory load");
    }
}

class Disk {
    void read() {
        System.out.println("Disk read");
    }
}

/**
 * Facade
 * 外观类：封装复杂系统
 */
class ComputerFacade {

    private CPU cpu = new CPU();
    private Memory memory = new Memory();
    private Disk disk = new Disk();

    public void start() {

        // Simplified process
        // 对外只暴露一个简单方法
        cpu.start();
        memory.load();
        disk.read();
    }
}

