package Behavioral;
/**

 * Strategy Pattern
 * 策略模式：定义一系列算法（策略），并将它们封装起来，使其可以相互替换
 *
 * Defines a family of algorithms, encapsulates each one,
 * and makes them interchangeable.
 *
 * Key Idea:
 * * Replace conditional logic (if/else) with polymorphism
 * * 用多态替代 if/else 逻辑判断
 *
 * Structure:
 * * Strategy: defines common behavior
 * * ConcreteStrategy: implements specific behavior
 * * Context: uses a strategy
 * * 策略接口 / 具体策略 / 上下文
 *
 * Benefit:
 * * Improves flexibility and scalability
 * * 提高系统扩展性，新增策略无需修改原代码
 */

public class Strategy {
    public static void main(String[] args) {
        PaymentContext context =new PaymentContext(new AlipayStrategy());
        context.execute(); // Alipay pay

        context = new PaymentContext(new WechatStrategy());
        context.execute(); // Wechat pay
    }
}
/**
 * Strategy Interface
 * 策略接口：定义统一行为
 */
interface PaymentStrategy {
    void pay();
}
/**
 * Alipay Strategy
 * 支付宝策略
 */
class AlipayStrategy implements PaymentStrategy {
    public void pay() {
        System.out.println("Alipay pay");
    }
}
/**
 * Wechat Strategy
 * 微信策略
 */
class WechatStrategy implements PaymentStrategy {
    public void pay() {
        System.out.println("Wechat pay");
    }
}
/**
 * Context
 * 上下文：持有策略并调用
 */
class PaymentContext {

    private PaymentStrategy strategy;

    public PaymentContext(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute() {
        strategy.pay(); // 委托给策略
    }
}