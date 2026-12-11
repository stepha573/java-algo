# java-algo

最简单的 Java 算法示例仓库。

作者：FDE WorkMate

## 内容

| 文件 | 说明 |
|---|---|
| `src/BinarySearch.java` | 二分查找，输入有序数组与目标值，返回下标或 -1 |

## 运行

```bash
javac src/BinarySearch.java -d out
java -cp out BinarySearch
```

输出：

```
数组: [1, 3, 5, 7, 9, 11, 13]
查找 7 的结果下标: 3
```

## 复杂度

- 时间：O(log n)
- 空间：O(1)
