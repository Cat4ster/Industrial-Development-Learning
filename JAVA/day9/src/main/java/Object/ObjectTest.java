package Object;

public class ObjectTest {
    public static void main(String[] args) {
        Student s=new Student("并",48);
        System.out.println(s);//Object.Student@48140564
        /*public void println(Object x) {
            String s = String.valueOf(x);
            synchronized (this) {
                print(s);
                newLine();
        }
    }*/
        /*public static String valueOf(Object obj) {
            return (obj == null) ? "null" : obj.toString();
    }*/
        /*public String toString() {
            return getClass().getName() + "@" + Integer.toHexString(hashCode());
    }*/

    }

}
