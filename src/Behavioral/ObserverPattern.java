package Behavioral;

import java.util.ArrayList;
import java.util.List;
/**

 * Observer Pattern
 * 观察者模式：定义对象间一对多的依赖关系，当一个对象状态变化时，
 * 所有依赖它的对象都会收到通知并自动更新
 *
 * Defines a one-to-many dependency between objects so that when one object
 * changes state, all its dependents are notified and updated automatically.
 *
 * Key Idea:
 * * Publish-Subscribe mechanism
 * * 发布-订阅机制
 *
 * Structure:
 * * Subject: maintains observers and notifies them
 * * Observer: receives updates
 * * 被观察者（发布者） / 观察者（订阅者）
 *
 * Benefit:
 * * Decouples sender and receivers
 * * 解耦发布者与订阅者，便于扩展
 */

public class ObserverPattern {

    public static void main(String[] args) {
        Subject subject = new Subject();

        subject.subscribe(new User("张三"));
        subject.subscribe(new User("李四"));

        subject.notifyObservers("New message!");
    }
}
/**
 * Observer
 * 观察者接口：接收通知
 */
interface Observer {
    void update(String message);
}
/**
 * Concrete Observer
 * 具体观察者
 */
class User implements Observer {

    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}
/**
 * Subject
 * 被观察者：负责通知所有观察者
 */
class Subject {

    private List<Observer> observers = new ArrayList<>();

    // 注册
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    // 通知
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }
}