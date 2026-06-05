package Behavioral;

import java.util.HashMap;
import java.util.Map;
/**

 * State Pattern
 * 状态模式：允许对象在内部状态发生变化时改变其行为，使其看起来像修改了类
 *
 * Allows an object to alter its behavior when its internal state changes.
 * 将不同状态下的行为封装到独立的状态类中。
 *
 * Key Idea:
 * * Replace conditional logic (if/else) with state objects
 * * 用状态对象替代复杂的 if/else 状态判断
 *
 * Structure:
 * * Context: holds current state and delegates behavior
 * * State: defines common behavior interface
 * * ConcreteState: implements behavior for each state
 * * 上下文 / 状态接口 / 具体状态实现
 *
 * Benefit:
 * * Simplifies state-based logic and improves maintainability
 * * 简化状态判断逻辑，提高可维护性和扩展性
 */

public class StatePattern {

    public static void main(String[] args) {
        //simple state
        Context context = new Context(new NewState());

        context.request(); // NEW → PROCESSING
        context.request(); // PROCESSING → DONE
        context.request(); // DONE

        //stateMachine
        StateMachine sm = new StateMachine();

        // Define state transitions
        // 定义状态流转
        sm.addTransition("NEW", "pay", "PAID");
        sm.addTransition("PAID", "ship", "SHIPPED");
        sm.addTransition("SHIPPED", "confirm", "DONE");

        // 初始化上下文
        OrderContext ctx = new OrderContext("NEW", sm);

        ctx.handle("pay");      // NEW -> PAID
        ctx.handle("ship");     // PAID -> SHIPPED
        ctx.handle("confirm");  // SHIPPED -> DONE
    }
}
/**
 * State Interface
 * 状态接口：定义不同状态下的行为
 */
interface State {
    void handle(Context context);
}
/**
 * New State
 * 初始状态
 */
class NewState implements State {

    @Override
    public void handle(Context context) {
        System.out.println("State: NEW → PROCESSING");

        //switch the state
        // 状态切换（关键！！！）
        context.setState(new ProcessingState());
    }
}
/**
 * Processing State
 * 处理中状态
 */
class ProcessingState implements State {

    @Override
    public void handle(Context context) {
        System.out.println("State: PROCESSING → DONE");

        context.setState(new DoneState());
    }
}
/**
 * Done State
 * 完成状态
 */
class DoneState implements State {

    @Override
    public void handle(Context context) {
        System.out.println("Already DONE");
    }
}
/**
 * Context
 * 上下文：持有当前状态
 */
class Context {

    private State state;

    public Context(State state) {
        this.state = state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void request() {
        state.handle(this); // 委托给状态处理
    }
}

/**

 * Map-based State Machine
 * 基于Map实现的状态机（支持动态扩展）
 *
 * Key Idea:
 * * Use Map to define state transitions
 * * 使用Map定义状态流转关系
 *
 * Features:
 * * Dynamic transition (no hardcoding)
 * * 支持动态扩展（无需修改代码）
 * * Easy to maintain
 * * 易维护
 */
class StateMachine {

    /**
     * State transition map
     * 状态流转表：当前状态 -> (事件 -> 下一个状态)
     */
    private final Map<String, Map<String, String>> transitions = new HashMap<>();

    /**
     * Register a transition
     * 注册状态流转
     *
     * @param from 当前状态
     * @param event 触发事件
     * @param to 下一个状态
     */
    public void addTransition(String from, String event, String to) {
        transitions
                .computeIfAbsent(from, k -> new HashMap<>())
                .put(event, to);
    }

    /**
     * Get next state
     * 获取下一个状态
     *
     * @param current 当前状态
     * @param event 触发事件
     * @return 下一个状态
     */
    public String nextState(String current, String event) {
        Map<String, String> eventMap = transitions.get(current);

        if (eventMap == null) {
            throw new RuntimeException("No transitions defined for state: " + current);
        }

        String next = eventMap.get(event);

        if (next == null) {
            throw new RuntimeException(
                    "No transition for event [" + event + "] from state [" + current + "]"
            );
        }

        return next;
    }

}

/**

 * Context
 * 上下文：持有当前状态
 */
class OrderContext {

    private String state;
    private final StateMachine stateMachine;

    public OrderContext(String initState, StateMachine stateMachine) {
        this.state = initState;
        this.stateMachine = stateMachine;
    }

    /**

     * Trigger event
     * 触发事件，驱动状态流转
     */
    public void handle(String event) {
        System.out.println("Current: " + state + ", Event: " + event);

        state = stateMachine.nextState(state, event);

        System.out.println("Next: " + state);
    }

    public String getState() {
        return state;
    }
}

