package dec22;

public class Main {

    public static void main(String[] args) {
        String s = "Hello";
        String s1 = "Hello world";
        String s2 = new String("Hello");
        String a = s+s1;
       // System.out.println(a);

//        System.out.println(s == s1);
//        System.out.println(s == s2);
//        System.out.println(s.equals(s1));
//        System.out.println(s.equals(s2));
        s.concat(" world");
        System.out.println(s);

        StringBuilder result = new StringBuilder(" ");

        for (int i = 0; i < 1000; i++) {
            result.append( i).append(" ");
        }

        System.out.println(result);


        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" world");

        sb.insert(0,"Hi, ");
        sb.reverse();
        System.out.println(sb);

        StringBuffer sb1 = new StringBuffer("Hello");
        sb1.append(",hello, hello");
        System.out.println(sb1);




    }





}