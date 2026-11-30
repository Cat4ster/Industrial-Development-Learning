package 基本类型包装类;
/*int和String的相互转换*/

public class int和String的相互转换 {
    public static void main(String[] args) {
        //int---String
        int number = 100;
        String s1 = "" + number;//字符串参与加法运算其实是字符串连接，可以把他变为字符串
        System.out.println(s1);
        //方式2  valueOf()
        String s2 = String.valueOf(number);
        System.out.println(s2);
        System.out.println("----------------------------");
        //String---int
        String s = "100";
        //方式1 String---Integer---int
        Integer i = Integer.valueOf(s);
        int x = i.intValue();
        System.out.println(x);
        //方式2
        int y=Integer.parseInt(s);
        System.out.println(y);

    }
}