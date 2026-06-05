package Behavioral;
/**
 * Command Pattern
 * 命令模式：将请求封装为对象，从而将请求的发送者与接收者解耦
 *
 * Encapsulates a request as an object, allowing parameterization of clients
 * with different requests, and decoupling the sender from the receiver.
 *
 * Key Idea:
 * * Turn actions (method calls) into objects
 * * 将操作（方法调用）封装成对象
 *
 * Structure:
 * * Command: defines execution interface
 * * ConcreteCommand: binds receiver and action
 * * Receiver: performs the actual work
 * * Invoker: triggers command execution
 * * 命令接口 / 具体命令 / 接收者 / 调用者
 *
 * Benefit:
 * * Decouples caller and executor
 * * 解耦调用者与执行者
 * * Supports extensibility, queuing, and undo operations
 * * 支持扩展、队列化以及撤销操作
 */
public class CommandPattern {

    public static void main(String[] args) {

        Light light = new Light();

        Command on = new TurnOnCommand(light);
        Command off = new TurnOffCommand(light);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(on);
        remote.pressButton(); // Light ON

        remote.setCommand(off);
        remote.pressButton(); // Light OFF
    }
}
/**
 * Command Interface
 * 命令接口：定义执行方法
 */
interface Command {
    void execute();
}
/**
 * Receiver
 * 接收者：真正执行操作的对象
 */
class Light {

    public void turnOn() {
        System.out.println("Light ON");
    }

    public void turnOff() {
        System.out.println("Light OFF");
    }
}
/**
 * TurnOnCommand
 * 开灯命令
 */
class TurnOnCommand implements Command {

    private Light light;

    public TurnOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        // Delegate to receiver
        // 委托给真正执行者
        light.turnOn();
    }
}
/**
 * TurnOffCommand
 * 关灯命令
 */
class TurnOffCommand implements Command {

    private Light light;

    public TurnOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }
}
/**
 * Invoker
 * 调用者：触发命令执行
 */
class RemoteControl {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute(); // 不知道具体是谁执行
    }
}