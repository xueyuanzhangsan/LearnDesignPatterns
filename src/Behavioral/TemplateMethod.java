package Behavioral;
/**

 * Template Method Pattern
 * 模板方法模式：定义算法的整体流程（骨架），将部分步骤延迟到子类实现
 *
 * Defines the skeleton of an algorithm in a base class,
 * allowing subclasses to implement specific steps.
 *
 * Key Idea:
 * * Fix the overall process, allow subclasses to customize certain steps
 * * 固定流程，子类扩展具体步骤
 *
 * Structure:
 * * Template Method: defines the algorithm flow (final)
 * * Abstract Steps: implemented by subclasses
 * * 模板方法（流程） + 抽象步骤（子类实现）
 *
 * Benefit:
 * * Promotes code reuse and enforces consistent process structure
 * * 提高代码复用性，规范流程结构
 */

public class TemplateMethod {
    public static void main(String[] args) {

        ProcessTemplate p1 = new ProcessA();
        p1.process();

        ProcessTemplate p2 = new ProcessB();
        p2.process();
    }
}
/**
 * Template Method Pattern
 * 模板方法模式：定义算法骨架，将部分步骤延迟到子类实现
 *
 * Defines the skeleton of an algorithm, deferring some steps to subclasses.
 */
abstract class ProcessTemplate {

    // Template method（模板方法）
    // 定义流程（不能被子类改变）
    public final void process() {
        step1();
        step2(); // 可变
        step3();
    }

    private void step1() {
        System.out.println("Step 1: fixed");
    }

    // Abstract method（抽象步骤）
    // 子类必须实现
    protected abstract void step2();

    private void step3() {
        System.out.println("Step 3: fixed");
    }
}
/**
 * Concrete implementation A
 * 具体实现A
 */
class ProcessA extends ProcessTemplate {
    @Override
    protected void step2() {
        System.out.println("Step 2: A implementation");
    }
}
/**
 * Concrete implementation B
 * 具体实现B
 */
class ProcessB extends ProcessTemplate {
    @Override
    protected void step2() {
        System.out.println("Step 2: B implementation");
    }
}