package Structural;
import java.util.ArrayList;
import java.util.List;
/**

 * Composite Pattern
 * 组合模式：将对象组合成树形结构，使单个对象和组合对象可以统一处理
 *
 * Composes objects into tree structures to represent part-whole hierarchies.
 * 将对象组织为树结构（部分-整体关系）。
 *
 * Key Idea:
 * * Treat individual objects and groups uniformly
 * * 对单个对象和组合对象使用统一接口
 *
 * Structure:
 * * Leaf: single object (no children)
 * * Composite: contains child nodes
 * * 叶子节点：没有子节点
 * * 组合节点：包含子节点
 *
 * Benefit:
 * * Eliminates type checking (no instanceof)
 * * 避免类型判断（无需 if/instanceof）
 * * Simplifies tree structure processing
 * * 简化树结构的递归处理
 */
public class Composite {

    public static void main(String[] args) {
        FolderNode root = new FolderNode("root");

        FileNode file1 = new FileNode("a.txt");
        FileNode file2 = new FileNode("b.txt");

        FolderNode subFolder = new FolderNode("sub");
        subFolder.add(new FileNode("c.txt"));

        root.add(file1);
        root.add(file2);
        root.add(subFolder);

        // 统一调用
        root.show();
    }
}

/**
 * Component
 * 组件接口：定义统一行为（关键）
 */
interface Node {
    void show();
}

/**
 * Leaf
 * 叶子节点：最小单元（没有子节点）
 */
class FileNode implements Node {

    private String name;

    public FileNode(String name) {
        this.name = name;
    }

    @Override
    public void show() {
        System.out.println("File: " + name);
    }
}

/**
 * Composite
 * 组合节点：可以包含子节点
 */
class FolderNode implements Node {

    // Store children
    // 存储子节点（关键）
    private List<Node> children = new ArrayList<>();

    private String name;

    public FolderNode(String name) {
        this.name = name;
    }

    public void add(Node node) {
        children.add(node);
    }

    @Override
    public void show() {
        System.out.println("Folder: " + name);

        // Traverse children
        // 递归调用子节点
        for (Node node : children) {
            node.show();
        }
    }
}
/**

 * Composite Pattern - Key Understanding Summary
 * 组合模式核心理解总结
 *
 * ================================
 * 1. Problem（问题）
 * ================================
 * In real scenarios (e.g., menu tree), we already use recursion:
 * 在实际开发中（如菜单树），通常已经使用递归：
 *
 * * Query flat data from DB
 * * 根据 pid 构建树结构
 * * 手动递归处理子节点
 *
 * So the question is:
 * 那问题是：
 *
 * Why do we still need Composite Pattern?
 * 为什么还需要组合模式？
 *
 *
 * ================================
 * 2. Reason（原因）
 * ================================
 * Traditional approach separates data and behavior:
 * 传统方式是“数据 + 外部递归逻辑”：
 *
 * * Data structure: List / Map
 * * Behavior: recursive function outside
 *
 * This leads to:
 * 会导致：
 *
 * * Frequent type checking (if / instanceof)
 * * 频繁类型判断
 *
 * * Scattered logic (tree processing not encapsulated)
 * * 逻辑分散（树处理不在对象内部）
 *
 *
 * ================================
 * 3. Composite Solution（组合模式解决方案）
 * ================================
 * Composite encapsulates tree structure and behavior into objects:
 * 组合模式将“树结构 + 行为”封装到对象中：
 *
 * * Each node holds its children
 * * 每个节点持有子节点
 *
 * * Each node handles its own behavior (recursive call)
 * * 每个节点负责自身行为（递归调用）
 *
 * So instead of:
 * 代替：
 *
 * ```
 external recursion + type checking
 ```
 *
 * We use:
 * 我们可以：
 *
 * ```
 node.operation()
 ```
 *
 *
 * ================================
 * 4. Summary（总结）
 * ================================
 * * Traditional: data + external recursion
 * 传统方式：数据 + 外部递归
 *
 * * Composite: object = data + behavior
 * 组合模式：对象 = 数据 + 行为
 *
 * Key takeaway:
 * 核心结论：
 *
 * Composite does not replace tree building,
 * but moves recursive behavior into the object itself.
 *
 * 组合模式并不是替代构建树，
 * 而是把“递归逻辑”内聚到对象内部。
 */
