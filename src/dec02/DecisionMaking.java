package dec02;

public class DecisionMaking {

    public static void main(String[] args) {

        boolean isRaining = true;
        boolean isRainingHeavily = false;
        int a = 10;
        int b = 6;

        if(isRaining){
            if(isRainingHeavily){
                System.out.println("I will wear raincoat"); //
            }
            System.out.println("I will carry umbrella"); //
        } else {
            System.out.println("I will put sunglasses");
        }

        if(a == 0){
            System.out.println("Num is Zero");
        } else if( a > 0 ) {
            System.out.println("Num is positive");
        } else {
            System.out.println("Num is negative");
        }


        int b1 = a > b ? a : b;
        System.out.println("Number "+b1 +" is greater");

    }



}
