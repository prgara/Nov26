package dec19;

public class Main {

    public static void main(String[] args) {

        int[][] arr = new int[2][3];
        arr[0][0] = 10;
        arr[0][1] = 10;
        arr[0][2] = 20;
        arr[1][0] = 30;
        arr[1][1] = 50;
        arr[1][2] = 30;


        System.out.println(arr[1][0]);


        int[][] seats = {
                {1,0},
                {1,1},
                {0,0}
        };

        System.out.println(seats.length); // rows
        System.out.println(seats[0].length); // col


        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }


        for (int[] ele:seats){
            for (int i: ele){
                System.out.print(i + " ");
            }
        }


    }
}
