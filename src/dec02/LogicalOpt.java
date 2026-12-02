package dec02;

public class LogicalOpt {
    public static void main(String[] args) {

        int x = 10;
        int y = 25;
        int a = 18;
        int b = 10;
        System.out.println(x<y && x==y); //F   10 < 25
        System.out.println(x>=a && a!=b);//F
        System.out.println(x<=b || x<=y);//T
        System.out.println(x!=y || a==b);//T
        System.out.println(!(x==a));
    }
}
