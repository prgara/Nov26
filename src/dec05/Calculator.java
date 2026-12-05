package dec05;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num :");
        int firstNum = sc.nextInt();
        System.out.println("Enter second num :");
        int secondNum = sc.nextInt();

        System.out.println("Enter any operation from add,div,mul,div:");
        String opt = sc.next();


        switch (opt){
            case "+":
                System.out.println(firstNum+secondNum);
                break;
            case "*":
                System.out.println(firstNum*secondNum);
                break;
            default:
                System.out.println("Please choose opt from given options only");
        }

    }
}
