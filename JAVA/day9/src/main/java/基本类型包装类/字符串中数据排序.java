package 基本类型包装类;
//有一个字符串：“91 27 46 38 50”,写程序让最终的输出结果为：”27 38 46 50 91“

import java.util.Arrays;

public class 字符串中数据排序 {
    public static void main(String[] args) {
        //最麻烦的地方就是把每一个数字都拿出来放到一个int数组里面
        String s = "91 27 46 38 50";
        String[] strArray = s.split(" ");
//        for(String s1:strArray){
//            System.out.println(s1);
//        }
        int[] intArray = new int[strArray.length];
        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = Integer.parseInt(strArray[i]);
        }
        for (int i = 0; i < intArray.length; i++) {
            System.out.println(intArray[i]);
        }

        Arrays.sort(intArray);

        for (int i = 0; i < intArray.length; i++) {
            System.out.print(intArray[i] + " ");
        }
        System.out.println();
        StringBuilder s1 = new StringBuilder();
        for (int i = 0; i < intArray.length; i++) {
            if (i == intArray.length - 1) {
                s1.append(intArray[i]);
            } else {
                s1.append(intArray[i]).append(" ");
            }
        }
        String result = s1.toString();
        System.out.println(result);




    }
}
