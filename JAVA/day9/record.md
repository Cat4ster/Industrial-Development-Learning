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
