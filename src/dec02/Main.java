package dec02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int x = 10; // --- assignment opt.

       // x-=5; // x = x-5
        System.out.println(x);


        int y = 20;

        boolean a = x<=y;
        System.out.println(a);

        boolean s = x!=y;
        System.out.println(s);

        // data type       var         assgn           value
        int                  h            =              99;
       // data type        var         assgn          value
        Scanner            sc           =           new Scanner(System.in);
        System.out.println("Please enter a num: ");
        int i = sc.nextInt();
        System.out.println(i);


    }
}
