package Behavioral;

import java.util.Arrays;
import java.util.List;
/**

 * Visitor Pattern
 * 访问者模式：在不修改对象结构的前提下，为其增加新的操作（行为）
 *
 * Allows adding new operations to a set of object structures without modifying their classes.
 * 将行为从对象结构中分离出来，实现对功能的扩展。
 *
 * Key Idea:
 * * Separate data structure and operations
 * * 将数据结构与行为解耦
 *
 * Structure:
 * * Element: defines accept(Visitor)
 * * ConcreteElement: implements accept
 * * Visitor: defines visit methods for each element type
 * * ConcreteVisitor: implements specific operations
 * * 元素 / 具体元素 / 访问者 / 具体访问者
 *
 * Benefit:
 * * Easy to add new operations without modifying existing classes
 * * 新增功能无需修改原有类（符合开闭原则：对行为扩展开放）
 * * Keeps object structure stable
 * * 保持数据结构稳定
 *
 * Trade-off:
 * * Hard to add new element types (violates OCP for structure)
 * * 新增元素类型需要修改所有 Visitor（结构扩展困难）
 *
 * Usage Scenario:
 * * Stable object structure with frequently changing operations
 * * 数据结构稳定，但功能经常扩展的场景（如编译器、AST处理）
 */

public class VisitorPattern {

    public static void main(String[] args) {

        List<FileElement> elements = Arrays.asList(
                new File(),
                new Folder()
        );

        Visitor visitor = new PrintVisitor();
        for (FileElement e : elements) {
            e.accept(visitor);
        }
    }
}
/**
 * Element
 * 元素接口：接受访问者
 */
interface FileElement {
    void accept(Visitor visitor);
}
/**
 * File
 * 文件
 */
class File implements FileElement {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this); // 关键！！！
    }
}
/**
 * Folder
 * 文件夹
 */
class Folder implements FileElement {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
/**
 * Visitor
 * 访问者：定义操作
 */
interface Visitor {

    void visit(File file);

    void visit(Folder folder);
}
/**
 * PrintVisitor
 * 打印功能
 */
class PrintVisitor implements Visitor {

    public void visit(File file) {
        System.out.println("Print File");
    }

    public void visit(Folder folder) {
        System.out.println("Print Folder");
    }
}
/**
 * SizeVisitor
 * 统计功能
 */
class SizeVisitor implements Visitor {

    public void visit(File file) {
        System.out.println("File size calculated");
    }

    public void visit(Folder folder) {
        System.out.println("Folder size calculated");
    }
}
