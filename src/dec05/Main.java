package dec05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //data type         var        assgn          value
        int                  x           =             10;
        Scanner           scanner        =         new Scanner(System.in); // creating an object of scanner
        System.out.println("Please input a number for a day : ");
       int day = scanner.nextInt();

//       if (day ==1){
//           System.out.println("Today is Sunday");
//       } else if(day ==2){
//           System.out.println("today is Monday");
//       } else if (day ==3) {
//           System.out.println("today is Tuesday");
//       } else {
//           System.out.println("Num should be between 1-7");
//       }


        switch (day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
            case 7: // fall-through
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Enter value b/w 1-7 only");
        }

        scanner.close();

    }
}
