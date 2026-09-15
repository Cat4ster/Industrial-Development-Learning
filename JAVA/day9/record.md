# Java 学习记录：day9

## 2026-09-15

### 1. Java API 的基本概念

API 是 Java 提供的已经编写好的类和方法的说明及使用方式。学习 API 时，重点关注：

```text
类的作用
构造方法
成员变量
成员方法
方法参数
返回值
```

`Math` 是 Java 提供的数学工具类，可以进行绝对值、取整、比较、幂运算和随机数等常用数字运算。

`Math` 类中的常用方法大多是静态方法，因此不需要创建 `Math` 对象，可以直接通过类名调用：

```java
Math.abs(-88);
Math.max(10, 9);
Math.pow(2.0, 3.0);
```

调用形式是：

```text
类名.方法名(参数)
```

### 2. `Math.abs()`：绝对值

当前代码：

```java
System.out.println(Math.abs(88));
System.out.println(Math.abs(-88));
```

`Math.abs()` 返回参数的绝对值，也就是一个数距离 0 的大小，不考虑正负号：

```text
Math.abs(88)  -> 88
Math.abs(-88) -> 88
```

### 3. `Math.ceil()`：向上取整

当前代码：

```java
System.out.println(Math.ceil(12.34));
System.out.println(Math.ceil(12.56));
```

`Math.ceil()` 返回大于或等于参数的最小整数，但返回值类型是 `double`：

```text
Math.ceil(12.34) -> 13.0
Math.ceil(12.56) -> 13.0
```

可以理解为“只要不小于原数，就取最小的那个整数”。

例如：

```text
Math.ceil(12.0)  -> 12.0
Math.ceil(-12.3) -> -12.0
```

### 4. `Math.floor()`：向下取整

当前代码：

```java
System.out.println(Math.floor(12.34));
System.out.println(Math.floor(12.56));
```

`Math.floor()` 返回小于或等于参数的最大整数，返回值类型也是 `double`：

```text
Math.floor(12.34) -> 12.0
Math.floor(12.56) -> 12.0
```

这里应准确理解为“向下取整”，不是简单地截掉小数部分。负数时尤其要注意：

```text
Math.floor(-12.3) -> -13.0
```

因为 `-13.0` 才是小于或等于 `-12.3` 的最大整数。

### 5. `Math.round()`：四舍五入取整

当前代码：

```java
System.out.println(Math.round(12.34F));
System.out.println(Math.round(12.56F));
```

运行结果：

```text
Math.round(12.34F) -> 12
Math.round(12.56F) -> 13
```

本次参数后面的 `F` 表示这是一个 `float` 类型的字面量：

```java
12.34F
```

`Math.round(float)` 返回 `int`；`Math.round(double)` 返回 `long`。当前代码使用 `float` 参数，所以输出的是 `int`。

### 6. `Math.max()` 和 `Math.min()`：比较大小

当前代码：

```java
System.out.println(Math.max(10, 9));
System.out.println(Math.min(10, 9));
```

运行结果：

```text
Math.max(10, 9) -> 10
Math.min(10, 9) -> 9
```

含义：

```text
Math.max(a, b) -> 返回 a 和 b 中较大的值
Math.min(a, b) -> 返回 a 和 b 中较小的值
```

### 7. `Math.pow()`：幂运算

当前代码：

```java
System.out.println(Math.pow(2.0, 3.0));
```

`Math.pow(a, b)` 表示计算 `a` 的 `b` 次幂：

```text
Math.pow(2.0, 3.0) -> 8.0
```

该方法返回 `double` 类型。

### 8. `Math.random()`：生成随机数

当前代码：

```java
System.out.println((int) (Math.random() * 100));
```

`Math.random()` 返回一个 `double` 类型的随机数，范围是：

```text
[0.0, 1.0)
```

含义是：

- 可能取到 `0.0`。
- 取不到 `1.0`。
- 每次运行通常会得到不同的小数。

乘以 `100` 后，范围变成：

```text
[0.0, 100.0)
```

再通过强制类型转换转换成 `int`：

```java
(int) (Math.random() * 100)
```

最终能够得到 `0` 到 `99` 之间的整数，不能得到 `100`：

```text
0 <= (int)(Math.random() * 100) <= 99
```

这里的 `(int)` 是强制类型转换，会直接舍弃小数部分，不是四舍五入。

### 9. 本次代码运行结果

使用 JDK 8 的 `javac` 编译 `day9/src/main/java` 下全部 Java 源码通过，并运行 `Api.MathTest` 成功。本次随机数结果为 `83`：

```text
88
88
-----------
13.0
13.0
-----------
12.0
12.0
-----------
12
13
-----------
10
9
-----------
8.0
-----------
83
```

除最后一行随机数外，其他结果每次运行都应保持一致。

### 10. 当前代码中的小提示

`Api/main.java` 中使用了小写类名：

```java
public class main {
}
```

这段代码可以编译，但 Java 的类名通常使用大写字母开头，后续可以按照命名规范改为：

```java
public class Main {
}
```

这只是命名规范建议，不影响当前程序运行。

### 11. day9 当前学习进度

```text
[已完成] 创建 day9 Maven 项目
[已完成] 了解 Java API 的基本概念
[已完成] 了解工具类可以通过类名调用静态方法
[已完成] 使用 Math.abs() 求绝对值
[已完成] 使用 Math.ceil() 向上取整
[已完成] 使用 Math.floor() 向下取整
[已完成] 使用 Math.round() 四舍五入取整
[已完成] 使用 Math.max() 和 Math.min() 比较大小
[已完成] 使用 Math.pow() 进行幂运算
[已完成] 使用 Math.random() 生成随机数
[待学习] 其他常用 API 类
[待巩固] 不同取整方法的区别和随机数范围计算
```

### 12. `System` 类

本次新增 `Api/SystemTest.java`，练习 `System` 类中的常用方法。

`System` 类不能被实例化，常用成员也是通过类名直接调用：

```java
System.out.println("开始");
System.exit(0);
System.currentTimeMillis();
```

`System.exit(0)` 表示终止当前 Java 虚拟机：

```java
// System.exit(0);
```

当前代码中这行被注释掉了，所以程序会继续执行并输出“结束”。如果取消注释，程序运行到这里就结束，后面的代码不会再执行。

`System.currentTimeMillis()` 返回当前时间距离 1970 年 1 月 1 日 00:00:00 的毫秒值：

```java
System.out.println(System.currentTimeMillis());
```

这类时间戳经常用来粗略统计程序运行耗时。例如当前代码中：

```java
long start = System.currentTimeMillis();
for (int i = 0; i < 10000; i++) {
    System.out.println(i);
}
long end = System.currentTimeMillis();
System.out.println(end - start);
```

含义是：先记录开始时间，执行循环输出 `0` 到 `9999`，再记录结束时间，最后用 `end - start` 得到这一段代码大约运行了多少毫秒。

本次运行时，`SystemTest` 的输出开头和结尾大致为：

```text
开始
结束
1789464381292
56.74354329312532
0
1
2
3
...
9998
9999
77
```

最后的 `77` 是本次循环打印耗时，单位是毫秒。这个数字每次运行可能不同。

### 13. `Object` 类和 `toString()`

本次新增 `Object/Student.java` 和 `Object/ObjectTest.java`。

`Object` 是 Java 类层次结构的根类。所有类都直接或间接继承 `Object`，所以普通类即使没有显式写 `extends Object`，也默认继承它。

`ObjectTest` 中：

```java
Student s = new Student("并", 48);
System.out.println(s);
```

直接打印对象时，`println(Object x)` 内部会调用对象的 `toString()` 方法。

如果没有重写 `toString()`，默认格式通常类似：

```text
类名@哈希值
```

例如注释中记录的：

```text
Object.Student@48140564
```

当前 `Student` 已经重写了 `toString()`：

```java
@Override
public String toString() {
    return "Student{" +
            "name='" + name + '\'' +
            ", age=" + age +
            '}';
}
```

所以实际输出变成更容易阅读的对象内容：

```text
Student{name='并', age=48}
```

### 14. `equals()` 方法

`Student` 中还重写了 `equals()`：

```java
@Override
public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;

    Student student = (Student) o;
    return age == student.age && Objects.equals(name, student.name);
}
```

默认情况下，`Object` 的 `equals()` 比较的是两个引用是否指向同一个对象。

重写后，可以按照对象内容比较两个 `Student` 是否相等。当前判断逻辑是：

```text
年龄相同，并且姓名相同 -> 两个 Student 相等
```

`Objects.equals(name, student.name)` 用来比较字符串内容，并且可以避免 `name` 为 `null` 时发生空指针异常。

当前 `ObjectTest` 暂时还没有实际调用 `equals()`，只是已经在 `Student` 中写好了重写方法。

### 15. `Arrays` 工具类

本次新增 `Arrays/Brray.java`，练习 `java.util.Arrays` 工具类：

```java
import java.util.Arrays;
```

当前代码：

```java
int[] arr = {21, 56, 848, 2, 62, 32};
Arrays.sort(arr);
System.out.println(Arrays.toString(arr));
```

`Arrays.sort(arr)` 会对数组进行升序排序：

```text
排序前：[21, 56, 848, 2, 62, 32]
排序后：[2, 21, 32, 56, 62, 848]
```

`Arrays.toString(arr)` 会把数组内容转换成字符串，方便直接打印数组中的元素。

如果直接打印数组变量：

```java
System.out.println(arr);
```

通常得到的不是数组内容，而是类似数组地址信息的字符串。因此打印数组内容时，使用 `Arrays.toString(arr)` 更合适。

本次运行结果：

```text
[2, 21, 32, 56, 62, 848]
```

### 16. 冒泡排序思想

`Api/main.java` 中补充了冒泡排序的概念。

冒泡排序是一种基础排序方式：对相邻的两个数据进行比较，把较大的数据放到后面。每一轮比较完成后，本轮最大的数会移动到当前范围的最后面。

如果有 `n` 个数据：

```text
总共需要比较 n - 1 轮
每完成一轮，下一轮少比较一个数据
```

例如数组长度为 6，则最多需要 5 轮比较。冒泡排序后续可以自己手写代码实现，本次主要先记录排序思想，并通过 `Arrays.sort()` 使用 Java 已经提供好的排序工具。

### 17. 工具类的设计思想

`Api/main.java` 中还记录了工具类的常见设计方式：

```text
构造方法使用 private 修饰
成员方法使用 public static 修饰
```

原因是：工具类通常不需要创建对象，只是把一组通用方法集中放在一个类中，通过类名直接调用。

类似当前学习到的：

```java
Math.abs(-88);
Arrays.sort(arr);
System.currentTimeMillis();
```

都是通过类名调用静态方法。

### 18. 基本类型包装类：`Integer`

本次新增 `基本类型包装类/Minmax.java`，练习 `Integer` 包装类中的常量：

```java
System.out.println(Integer.MAX_VALUE);
System.out.println(Integer.MIN_VALUE);
```

`Integer.MAX_VALUE` 表示 `int` 类型能表示的最大值：

```text
2147483647
```

`Integer.MIN_VALUE` 表示 `int` 类型能表示的最小值：

```text
-2147483648
```

这两个值说明 `int` 的取值范围是：

```text
-2147483648 到 2147483647
```

### 19. 本次新增代码运行结果

使用 JDK 8 的 `javac` 编译 `day9/src/main/java` 下全部 Java 源码通过，并运行了本次新增的几个测试类。

`Arrays.Brray`：

```text
[2, 21, 32, 56, 62, 848]
```

`Object.ObjectTest`：

```text
Student{name='并', age=48}
```

`基本类型包装类.Minmax`：

```text
2147483647
-2147483648
```

`Api.SystemTest` 会输出 `0` 到 `9999`，内容较多，本次只记录关键输出形态和最后的耗时。时间戳和耗时每次运行都可能不同。

### 20. day9 当前学习进度更新

```text
[已完成] System.exit() 终止 JVM
[已完成] System.currentTimeMillis() 获取当前时间毫秒值
[已完成] 使用 currentTimeMillis 统计代码运行耗时
[已完成] 了解 Object 是所有类的根类
[已完成] 重写 toString() 让对象打印更清楚
[已完成] 初步重写 equals() 比较对象内容
[已完成] 使用 Arrays.sort() 对数组排序
[已完成] 使用 Arrays.toString() 打印数组内容
[已完成] 了解冒泡排序基本思想
[已完成] 了解工具类的设计思想
[已完成] 使用 Integer.MAX_VALUE 和 Integer.MIN_VALUE 查看 int 范围
[待巩固] equals() 和 == 的区别
[待巩固] 手写冒泡排序代码
[待学习] 基本类型包装类的装箱、拆箱和字符串转换
```
