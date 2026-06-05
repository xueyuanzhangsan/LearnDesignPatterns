package Behavioral;
/**

 * Mediator Pattern
 * 中介者模式：通过引入一个中介对象来封装多个对象之间的交互，
 * 从而降低对象之间的耦合关系
 *
 * Defines an object that encapsulates how a set of objects interact.
 * Promotes loose coupling by preventing objects from referring to each other directly.
 *
 * Key Idea:
 * * Centralize communication between components
 * * 将对象之间的通信集中到中介者中
 *
 * Structure:
 * * Mediator: defines communication logic
 * * Component (Colleague): interacts via mediator
 * * 中介者 / 组件（通过中介者通信）
 *
 * Benefit:
 * * Reduces complex dependencies between objects
 * * 降低对象之间的复杂依赖关系
 * * Simplifies interaction logic
 * * 简化交互逻辑，便于扩展和维护
 *
 * Usage Scenario:
 * * UI component interaction (Button, Input, etc.)
 * * 组件交互（按钮、输入框等）
 * * Event-driven systems
 * * 事件驱动系统
 */

public class MediatorPattern {

    public static void main(String[] args) {
        EventMediator mediator = new EventMediator();

        InputBox input = new InputBox(mediator);
        Button button = new Button(mediator);

        input.input("hello");
        button.click();
    }
}
/**
 * Mediator
 * 中介者：协调组件之间的通信
 */
class EventMediator {

    public void notify(Component sender, String event) {

        if (event.equals("input")) {
            System.out.println("Mediator reacts to input event");

        } else if (event.equals("click")) {
            System.out.println("Mediator reacts to click event");
        }
    }
}


/**
 * Component
 * 抽象组件：通过中介者通信
 */
abstract class Component {

    protected EventMediator mediator;

    public Component(EventMediator mediator) {
        this.mediator = mediator;
    }
}
/**
 * InputBox
 * 输入框组件
 */
class InputBox extends Component {

    public InputBox(EventMediator mediator) {
        super(mediator);
    }

    public void input(String text) {
        System.out.println("Input: " + text);

        // 通知中介者
        mediator.notify(this, "input");
    }
}
/**
 * Button
 * 按钮组件
 */
class Button extends Component {

    public Button(EventMediator mediator) {
        super(mediator);
    }

    public void click() {
        System.out.println("Button clicked");

        mediator.notify(this, "click");
    }
}