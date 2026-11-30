package 基本类型包装类;

public class Integer类 {
    public static void main(String[] args) {
        /*Integer i1 = new Integer(100);
        System.out.println(i1);
        Integer i2 = new Integer("100");
//        Integer i2 = new Integer("abc");//NumberFormatException 字符串必须是由数字组成的否则解析不了

        System.out.println(i2);*/
        Integer i1 = Integer.valueOf(100);
        System.out.println(i1);
//        Integer i2 = Integer.valueOf("abc");//NumberFormatException 字符串必须是由数字组成的否则解析不了
        Integer i2 = Integer.valueOf("100");
        System.out.println(i2);
    }
}
