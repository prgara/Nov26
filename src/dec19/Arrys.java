package dec19;

public class Arrys {

    public static void main(String[] args) {
        char[] arr = {'h','e','l','l','o'};

        String s = "hello"; // string literal
        String a = "hello world";
//        System.out.println(s);

        String n = new String("hello world"); // using new keyword
        String z = new String("hello world"); // using new keyword
        String sh = new String("Mohit");
        // 1 obj will be created in SCP and 1 obj in heap.
        String mohit = new String("Mohit");
        // 1 obj in heap and no onj in SCP as SCP already have Mohit
//        System.out.println(n);


        String q = "Hello";// 1x54
//        String world = q.concat("World");//1x58
        System.out.println(q); //1x54
//        System.out.println(world); //1x54

        System.out.println(q.length());
        System.out.println(q.toLowerCase());
        System.out.println(q.toUpperCase());
        System.out.println(q.charAt(1));
        System.out.println(q.contains("lly"));
        System.out.println(q.indexOf("ll"));
        System.out.println(q.substring(1, 3));
        System.out.println(q.trim());

        System.out.println(q.equalsIgnoreCase("hello"));


    }
}


