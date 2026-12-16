package dec16;

public class ArrayReverse {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        for (int i = 0; i < arr.length/2; i++) {
            int j = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = j;
        }

        System.out.println("After reversing");
        for(int ele :arr){
            System.out.print(ele + " ");
        }
    }
}
