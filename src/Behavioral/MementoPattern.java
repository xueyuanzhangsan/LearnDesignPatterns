package Behavioral;

import java.util.Stack;
/**

 * Memento Pattern
 * 备忘录模式：在不暴露对象内部状态的情况下，捕获并保存其状态，
 * 以便在需要时恢复（回滚）
 *
 * Captures and externalizes an object's internal state without violating encapsulation,
 * so that the object can be restored to this state later.
 *
 * Key Idea:
 * * Save object state as a snapshot
 * * 将对象状态保存为快照
 *
 * Structure:
 * * Originator: creates and restores state
 * * Memento: stores state
 * * Caretaker: manages history
 * * 原始对象 / 备忘录 / 管理者
 *
 * Benefit:
 * * Supports undo/rollback functionality
 * * 支持撤销与回滚操作
 * * Keeps encapsulation (no internal exposure)
 * * 保持封装性，不暴露内部细节
 *
 * Usage Scenario:
 * * Undo/Redo (e.g., editors)
 * * 编辑器撤销/重做
 * * Transaction rollback
 * * 事务回滚
 */

public class MementoPattern {

    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.setContent("A");
        history.push(editor.save());

        editor.setContent("B");
        history.push(editor.save());

        editor.setContent("C");

        // 回滚
        editor.restore(history.pop()); // B
        editor.restore(history.pop()); // A

        System.out.println(editor.getContent());
    }
}
/**
 * Memento
 * 备忘录：保存对象状态
 */
class Memento {

    private final String state;

    public Memento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}
/**
 * Originator
 * 原始对象：创建和恢复状态
 */
class Editor {

    private String content;

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    // 保存状态
    public Memento save() {
        return new Memento(content);
    }

    // 恢复状态
    public void restore(Memento memento) {
        this.content = memento.getState();
    }
}
/**
 * Caretaker
 * 管理者：保存历史记录
 */
class History {

    private final Stack<Memento> stack = new Stack<>();

    public void push(Memento m) {
        stack.push(m);
    }

    public Memento pop() {
        return stack.pop();
    }
}