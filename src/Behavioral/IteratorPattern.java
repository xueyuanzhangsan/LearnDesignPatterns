package Behavioral;

import java.util.*;
/**

 * Iterator Pattern (Multi-Source Implementation)
 * 迭代器模式（多数据源实现）：提供统一方式遍历多个不同数据源
 *
 * Provides a unified way to iterate over elements from multiple heterogeneous
 * data sources (e.g., DB, Cache, MQ) without exposing their internal structures.
 * 将多个异构数据源（如数据库、缓存、消息队列）抽象为统一的数据访问方式。
 *
 * Key Idea:
 * * Decouple traversal logic from data sources
 * * 将遍历逻辑与具体数据源解耦
 *
 * Structure:
 * * Multiple data sources → individual iterators
 * * MultiSourceIterator → aggregates and iterates sequentially
 * * 多数据源 → 各自迭代器 → 统一迭代器组合遍历
 *
 * Benefit:
 * * Unified iteration across heterogeneous sources
 * * 屏蔽底层数据结构差异，实现统一访问
 * * Improves extensibility and maintainability
 * * 提高扩展性，新增数据源无需修改遍历逻辑
 *
 * Usage Scenario:
 * * Data aggregation (DB + Redis + MQ)
 * * 多数据源聚合（数据库 + 缓存 + 消息队列）
 */

public class IteratorPattern {

    public static void main(String[] args) {
        // 模拟不同数据源
        // Simulate different sources
        List<String> dbData = Arrays.asList("DB_User1", "DB_User2");
        Set<String> redisData = new HashSet<>(Arrays.asList("Redis_User1", "Redis_User2"));
        Queue<String> mqData = new LinkedList<>(Arrays.asList("MQ_User1", "MQ_User2"));

        // 转成 iterator
        List<Iterator<String>> sources = Arrays.asList(
                dbData.iterator(),
                redisData.iterator(),
                mqData.iterator()
        );

        // 统一 iterator
        Iterator<String> it = new MultiSourceIterator<>(sources);

        // 统一遍历
        while (it.hasNext()) {
            System.out.println(it.next());
        }

    }
}
/**

 * Unified Iterator for multiple data sources
 * 多数据源统一迭代器（DB + Cache + MQ）
 */
class MultiSourceIterator<T> implements Iterator<T> {

    // 多个数据源
    // Multiple iterators
    private final List<Iterator<T>> iterators;

    // 当前使用的 iterator
    private int currentIndex = 0;

    public MultiSourceIterator(List<Iterator<T>> iterators) {
        this.iterators = iterators;
    }

    @Override
    public boolean hasNext() {
        // 找到下一个有数据的 iterator
        // Find next non-empty iterator
        while (currentIndex < iterators.size()) {
            if (iterators.get(currentIndex).hasNext()) {
                return true;
            }
            currentIndex++;
        }
        return false;
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return iterators.get(currentIndex).next();
    }
}

