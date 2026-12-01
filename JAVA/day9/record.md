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

## 2026-12-01

本次根据 day9 当前源码和 Java 学习对话补充笔记。前面的日期保留为历史学习记录，本次新增示例的输出按代码逻辑推导，未重新运行全部 Java 练习。框架相关内容属于概念预习，后续还需要编写项目验证。

### 21. `Integer.valueOf()` 与包装类对象

对应文件为 `基本类型包装类/Integer类.java`。

`int` 是基本数据类型，`Integer` 是它对应的包装类。包装类使整数能够作为对象使用，例如后续集合中的 `List<Integer>`。

```java
Integer firstNumber = Integer.valueOf(100);
Integer secondNumber = Integer.valueOf("100");
System.out.println(firstNumber);
System.out.println(secondNumber);
```

两种调用分别接收整数和字符串，返回类型都是 `Integer`。以上两次打印的预期结果都是 `100`。

需要区分以下方法的返回类型。

| 表达式 | 作用 | 返回类型 |
| --- | --- | --- |
| `Integer.valueOf(100)` | 根据整数获得包装类对象 | `Integer` |
| `Integer.valueOf("100")` | 解析整数字符串，获得包装类对象 | `Integer` |
| `Integer.parseInt("100")` | 把整数字符串解析为基本类型整数 | `int` |
| `String.valueOf(100)` | 把整数转换为字符串 | `String` |

当前源码还保留了 `new Integer(...)` 的注释示例，实际练习使用 `Integer.valueOf(...)`。`valueOf()` 可能复用缓存对象，不能假定每次调用都会创建新对象。比较包装整数的数值时，需要根据类型使用 `equals()` 或拆箱后的数值比较。

### 22. `int` 与 `String` 的相互转换

对应文件为 `基本类型包装类/int和String的相互转换.java`。

整数转换为字符串，可以使用字符串拼接或 `String.valueOf()`。

```java
int number = 100;
String firstText = "" + number;
String secondText = String.valueOf(number);
```

`firstText` 和 `secondText` 的内容都是 `"100"`。字符串参与 `+` 运算时会进行拼接。

字符串转换为整数，当前代码练习了两种方式。

```java
String text = "100";
Integer wrappedNumber = Integer.valueOf(text);
int firstNumber = wrappedNumber.intValue();
int secondNumber = Integer.parseInt(text);
```

第一种经过 `String → Integer → int`，其中 `intValue()` 从包装类对象中取出基本类型整数。第二种直接使用 `parseInt()` 得到 `int`。

`Integer.valueOf("abc")` 和 `Integer.parseInt("abc")` 会抛出 `NumberFormatException`。输入需要符合整数格式，而且数值必须处于 `int` 的范围内。`"12.5"`、超出范围的数值或包含未清理空格的字符串，也无法直接按这种方式解析。

自动装箱、自动拆箱可先认识以下写法，后续再专门练习。

```java
Integer wrappedNumber = 100;
int number = wrappedNumber;
```

第一行会进行自动装箱，第二行会进行自动拆箱。本次源码明确练习的是 `valueOf()` 和 `intValue()`，不能据此认为自动转换及其边界情况已经熟练掌握。对值为 `null` 的 `Integer` 拆箱会产生空指针异常。

### 23. 字符串中的数字排序

对应文件为 `基本类型包装类/字符串中数据排序.java`。

练习目标是把 `"91 27 46 38 50"` 转换为 `"27 38 46 50 91"`。

完整处理过程如下。

```text
原始字符串
    ↓ split(" ")
字符串数组
    ↓ Integer.parseInt()
整数数组
    ↓ Arrays.sort()
升序排列的整数数组
    ↓ StringBuilder.append()
拼接后的内容
    ↓ toString()
最终字符串
```

先按空格拆分字符串。

```java
String source = "91 27 46 38 50";
String[] parts = source.split(" ");
```

此时每个元素仍然是字符串，例如 `parts[0]` 为 `"91"`。接着创建等长的整数数组，逐个转换后排序。

```java
int[] numbers = new int[parts.length];
for (int index = 0; index < parts.length; index++) {
    numbers[index] = Integer.parseInt(parts[index]);
}
Arrays.sort(numbers);
```

排序后的数组内容为 `[27, 38, 46, 50, 91]`。`Arrays.sort(numbers)` 直接修改传入数组，返回类型是 `void`。

这里先转成整数，是为了按照数值大小排序。字符串排序按照字符顺序比较，例如字符串 `"100"` 会排在 `"27"` 前面，而数值 `100` 大于 `27`。

最后把数字和空格追加到 `StringBuilder`，并通过 `toString()` 得到字符串。当前源码对最后一个元素单独判断，使最终字符串末尾没有多余空格。

当前输入是固定的单空格格式。面对用户输入时，还要考虑连续空格、空字符串和非数字内容。后续可以练习先检查空输入，再用 `trim()` 和 `split("\\s+")` 处理空白字符，并处理转换异常。

### 24. 对话问题：`append` 是什么意思

本次提问中的 `apend`，正确方法名是 `append`，含义是“追加到末尾”。

源码中的这句调用先追加当前数字，再追加一个空格。

```java
s1.append(intArray[i]).append(" ");
```

拆开后相当于以下两次调用。

```java
s1.append(intArray[i]);
s1.append(" ");
```

如果 `s1` 原来包含 `"27 "`，当前数字是 `38`，执行后就变为 `"27 38 "`。

`append()` 修改当前 `StringBuilder` 的内容，并返回当前对象，因此可以继续调用它的方法。

### 25. 链式调用与返回值

链式调用是把多个方法调用通过点号连接起来，后一个方法由前一个表达式返回的对象继续调用。

```java
StringBuilder builder = new StringBuilder();
builder.append(27).append(" ").append(38);
```

按照执行顺序，内容依次变为 `"27"`、`"27 "`、`"27 38"`。每次 `append()` 返回同一个 `StringBuilder` 对象，这几个调用共同修改它的内容。

也可以用中间变量观察返回值。

```java
StringBuilder builder = new StringBuilder();
StringBuilder returnedBuilder = builder.append(27);
returnedBuilder.append(" ");
```

这里 `builder` 和 `returnedBuilder` 指向同一个对象。变量有两个，对象仍然是同一个，所以最终内容为 `"27 "`。

判断能否继续链式调用，要查看当前方法的返回类型。

| 调用 | 返回类型 | 后续可以调用的方法 |
| --- | --- | --- |
| `builder.append(27)` | `StringBuilder` | `append()`、`toString()` 等 |
| `builder.toString()` | `String` | `length()`、`equals()` 等 |
| `text.length()` | `int` | 结果是基本类型数值 |
| `System.out.println(text)` | `void` | 没有可供继续调用的返回值 |

例如下面这条链最后得到字符串长度 `5`，其中空格也占一个字符。

```java
int length = new StringBuilder()
        .append(27)
        .append(" ")
        .append(38)
        .toString()
        .length();
```

`println()` 返回 `void`，所以 `System.out.println("你好").println("世界")` 无法编译。

链式调用不要求每一步都返回原对象。`append()` 返回当前对象，`toString()` 返回 `String`，后续可调用的方法随返回类型改变。阅读长链时，可以逐步拆开，用变量接住每一步的结果。

### 26. 结合整个仓库进行的学习阶段评估

本次对话查看了 day1～day9 的练习结构、学习笔记和 9 篇项目记录，并重点检查学生管理系统、面向对象综合练习和字符串排序代码。当前仓库有 137 个 Java 源文件，文件数量只用于说明范围，不能直接代表独立开发水平。

目前适合定位为“JavaSE 基础入门，开始综合运用，并有真实业务维护经验”。以下判断根据仓库中的代码和记录得出，独立熟练程度还需要通过现场编写功能确认。

| 知识或能力 | 当前证据和状态 |
| --- | --- |
| 基础语法 | 变量、判断、循环、数组、猜数字和评分计算已有练习 |
| 方法 | 练习过参数、返回值、重载和拆分计算方法 |
| 类与对象 | 已学习构造方法、封装、Getter/Setter、`this`、`super` |
| 面向对象 | 已接触继承、多态、抽象类、接口、内部类，并有组合案例 |
| 常用 API | 正在练习字符串、包装类、排序和转换，需要继续巩固返回类型 |
| 集合 | 当前源码主要使用 `ArrayList`，集合体系仍需要补充 |
| 真实项目 | 已接触数据链路、SQL 修改、字段扩展、权限和现场接口排查 |
| 独立后端开发 | 项目记录中仍有 AI 和师傅辅助，完整功能的独立编写需要继续训练 |

学生管理系统已将对象、集合、循环和多个方法结合起来，说明开始具备综合运用的基础。“运动员和教练”练习则把抽象父类、继承、接口和构造方法联系起来，这些都能帮助理解后续业务类。

看到框架代码时觉得陌生，主要是系统学习进度与工作代码涉及的知识范围存在差距。需要逐项连接已学语法与真实业务中的用途。

### 27. 学生管理系统暴露出的下一阶段练习重点

结合 `../day5/src/main/java/StudentManage/Management.java`，可以继续练习以下情况。

- 菜单输入字母时，处理 `Integer.parseInt()` 抛出的异常，使用户可以重新输入。
- 添加学生前检查 ID 是否重复。
- 修改不存在的学生时，输出明确反馈。
- 检查年龄等字段是否符合业务要求。
- 将菜单输入输出、学生业务和数据存储逐步拆分到不同类中。

这些属于后续改进目标，本次整理笔记时没有实现或验证这些改进。练习时要同时检查正常输入、错误输入、空数据和目标不存在等情况。

### 28. 何时开始学习 Spring Boot

当前可以开始认识 Spring 的概念，并用小项目继续补充基础。正式进行 Spring Boot 实践前，优先围绕以下四项练习。

| 学习重点 | 第一轮练习目标 |
| --- | --- |
| 集合与泛型 | 使用 `List<Student>` 保存学生，使用 `Map<String, Student>` 按 ID 查询，理解遍历与删除 |
| 异常 | 理解 `try/catch`、`throw`、`throws`，能处理输入错误并阅读异常信息 |
| SQL 与事务 | 独立编写单表增删改查、条件查询和简单联表，理解提交与回滚 |
| HTTP、JSON 与 Maven | 理解请求参数和 JSON 响应，会添加依赖并启动项目 |

这些是根据当前代码提出的学习安排，具体学习内容应随练习结果调整。IO、多线程、反射等内容可以继续穿插学习，遇到框架原理问题时再逐步深入。

对话中曾估计，每天有 1～2 小时有效练习，可以安排 2～4 周完成第一轮准备并尝试小型 Spring Boot 项目。这个时间只是安排参考，是否进入下一步应根据实际完成的练习判断。

### 29. Spring Bean 与依赖注入概念预习

Spring Bean 可以先理解为由 Spring 容器创建和管理的对象。依赖注入是把一个对象所需要的其他对象提供给它。

例如，一个处理学生业务的类需要查询学生数据，可以通过构造方法接收负责数据访问的对象。以下只展示类的结构，假设已经有 `StudentRepository` 类型。

```java
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
}
```

这里的成员变量、构造方法、参数和 `this` 都属于已经接触过的 Java 知识。`StudentService` 声明自己需要 `StudentRepository`，调用构造方法的一方负责传入对象。

在 Spring 中，将相关对象注册为 Bean 后，容器可以负责找到合适的依赖，并在创建 `StudentService` 时调用构造方法传入。这个过程称为构造方法注入。`@Service`、`@Component` 和配置类中的 `@Bean` 是后续需要学习的注册方式，组件扫描等配置决定哪些类会被容器识别。

day8 的“形参和返回值”案例已经练习过把对象作为参数传入，后续需要进一步理解对象之间长期协作和依赖的关系。

参考 [Spring 官方依赖注入文档](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html)。

### 30. `@Transactional` 与数据库事务概念预习

结合 MES 场景，一次报工可能需要先保存报工记录，再扣减对应库存。如果保存记录成功、扣减库存失败，就可能出现业务数据不一致。

数据库事务可以将这两次数据库修改放在同一个事务中，正常完成时提交，发生符合回滚规则的异常时撤销本次事务中的修改。`@Transactional` 用来声明方法或类的事务要求。

第一轮学习需要关注以下内容。

- 理解数据库的提交和回滚，再观察框架如何管理事务。
- 将需要共同成功的数据库修改放在合适的业务方法中。
- 确认事务管理器已配置、相关操作参与同一个事务，并通过支持事务的数据库存储执行。
- 实验时让第二次修改故意抛出异常，再查询第一次修改是否已回滚。

常见默认回滚规则是遇到 `RuntimeException` 或 `Error` 回滚，受检异常默认不会触发回滚，实际还要看注解属性和项目配置。如果异常被捕获后没有继续抛出或标记回滚，事务也可能正常提交。

在 Spring 默认代理模式下，事务通常通过代理调用生效，同一对象内部直接调用自己的事务方法不会因此触发事务拦截。后续学习时需要通过实验确认注解是否实际生效。

这里的示例讨论参与同一数据库事务的操作。事务对外部系统接口调用的影响，需要在学到跨系统业务时另外分析。

参考 [Spring 官方事务注解文档](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html)。

### 31. 下一阶段用学生管理系统连接基础与框架

继续沿用熟悉的学生管理需求，逐步增加能力。

```text
当前 ArrayList 学生管理系统
    ↓ 输入异常、重复 ID、查询反馈、字段校验
较完整的控制台业务
    ↓ 拆分菜单类、业务类、数据存储类
理解对象协作与分工
    ↓ 学习 SQL 和基础 JDBC，将数据保存到数据库
理解 Java 与数据库交互
    ↓ 通过 Spring Boot 提供 HTTP 接口
学习 Bean、依赖注入、请求参数和 JSON 响应
    ↓ 结合 MyBatis 完成查询和保存，并练习事务回滚
独立完成简单后端业务功能
```

当前代码和对话所反映的进度更新如下。

```text
[已练习] Integer.valueOf() 获得包装类对象
[已练习] intValue() 取出基本类型整数
[已练习] String.valueOf() 和字符串拼接
[已练习] Integer.parseInt() 解析整数
[已练习] split → 数值转换 → 排序 → 拼接的完整流程
[已讨论，待复写验证] append() 的返回值与链式调用
[已预习，待实践] Spring Bean、构造方法注入与 @Transactional
[待补充] 集合体系、异常、SQL、HTTP 和 JSON
[待巩固] 根据返回类型逐步读懂方法调用
[下一阶段目标] 自己完成按条件查询学生和保存数据两个接口
```

验收时应能说明请求参数如何进入后端、业务对象由谁创建、数据在哪里校验、SQL 在哪里执行，以及错误发生后如何反馈或回滚。可以查文档、参考已有代码并请 AI 评审，同时逐步增加自己编写和验证的部分。
