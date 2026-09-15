package Api;

public class MathTest {
    public static void main(String[] args) {
        System.out.println(Math.abs(88));//返回绝对值
        System.out.println(Math.abs(-88));
        System.out.println("-----------");
        System.out.println(Math.ceil(12.34));//返回大于或等于参数的最小double值，等于一个整数
        System.out.println(Math.ceil(12.56));//返回大于或等于参数的最小double值，等于一个整数
        System.out.println("-----------");
        System.out.println(Math.floor(12.34));//返回小于或等于参数的最小double值，等于一个整数
        System.out.println(Math.floor(12.56));
        System.out.println("-----------");
        System.out.println(Math.round(12.34F));//四舍五入取整数
        System.out.println(Math.round(12.56F));
        System.out.println("-----------");
        System.out.println(Math.max(10,9));//返回较大的
        System.out.println(Math.min(10,9));//返回较小的
        System.out.println("-----------");
        System.out.println(Math.pow(2.0,3.0));//返回a的b次幂的值
        System.out.println("-----------");
        System.out.println((int)(Math.random()*100));//返回值为double的正值，[0.0,1.0)也就是说能取到0.0但是取不到1.0

    }
}
