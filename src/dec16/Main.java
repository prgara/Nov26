package dec16;

public class Main {

    public static void main(String[] args) {
        int x = 10;
        int[] nums = new int[6];
        nums[0] = 10;
        nums[1] = 20;
        nums[2] = 30;
        nums[3] = 40;
        nums[4] = 50;
        nums[5] = 60;

        nums[2] = 10000;

//        System.out.println(nums[2]);

        boolean[] ans = {true,true,false,true,false};
//        System.out.println(ans[2]);
//        System.out.println(ans.length);

        for(int i=0;i<nums.length;i++){
//            System.out.println(nums[i]);
        }

        for(int ele: nums){
            System.out.println(ele);
        }

    }
}
