package Behavioral;
/**

 * Chain of Responsibility Pattern
 * 责任链模式：将请求沿着处理链依次传递，直到某个处理者处理该请求
 *
 * Passes a request along a chain of handlers until one of them handles it.
 * 将请求在多个处理器之间传递，实现解耦和灵活扩展。
 *
 * Key Idea:
 * * Each handler decides whether to handle the request or pass it to the next
 * * 每个处理器决定是否处理请求，否则传递给下一个节点
 *
 * Structure:
 * * Handler: defines the interface and holds the next handler
 * * ConcreteHandler: handles the request or delegates to next
 * * 处理器接口 / 具体处理器 / 链式结构
 *
 * Benefit:
 * * Decouples sender and receiver
 * * 解耦请求发送者与处理者
 * * Eliminates complex conditional logic (if/else)
 * * 消除复杂条件判断，提升扩展性
 */
public class ChainOfResponsibility {

    public static void main(String[] args) {
        Handler leader = new Leader();
        Handler manager = new Manager();
        Handler boss = new Boss();

        // 构建链（核心！！！）
        leader.setNext(manager);
        manager.setNext(boss);

        leader.handle(2); // Manager approved
    }
}

/**
 * Handler
 * 处理器抽象类：定义链结构
 */
abstract class Handler {

    // 下一个节点（关键！！！）
    protected Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }
    // 处理请求
    public abstract void handle(int level);
}
/**

 * Leader Handler
 * 组长处理器：处理低级别请求，否则传递给下一个处理器
 *
 * Handles low-level requests, otherwise forwards to the next handler.
 */
class Leader extends Handler {

    @Override
    public void handle(int level) {
        // Can handle this level
        // 能处理当前级别请求
        if (level <= 1) {
            System.out.println("Leader approved");

            // Pass to next handler
            // 传递给下一个处理器
        } else if (next != null) {
            next.handle(level);
        }
    }
}

/**

 * Manager Handler
 * 经理处理器：处理中等级别请求，否则继续传递
 *
 * Handles medium-level requests, otherwise delegates to next handler.
 */
class Manager extends Handler {

    @Override
    public void handle(int level) {
        // Can handle this level
        // 能处理当前级别请求
        if (level <= 2) {
            System.out.println("Manager approved");

            // Pass to next handler
            // 传递给下一个处理器
        } else if (next != null) {
            next.handle(level);
        }
    }
}

/**

 * Boss Handler
 * 老板处理器：处理最高级别请求或最终兜底
 *
 * Handles high-level requests or acts as the final handler in the chain.
 */
class Boss extends Handler {

    @Override
    public void handle(int level) {
        // Final handler
        // 最终处理节点
        if (level <= 3) {
            System.out.println("Boss approved");

            // No handler available
            // 没有处理者（兜底逻辑）
        } else {
            System.out.println("Rejected");
        }
    }
}
