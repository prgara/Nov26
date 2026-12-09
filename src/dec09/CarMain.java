package dec09;

public class CarMain {

    public static void main(String[] args) {

        int x = 10;

        Car honda = new Car(); // object
        honda.model = 2026;
        honda.brand = "Honda";
        honda.color = "Black";
        honda.price = 48000.0;

        System.out.println("Honda model is " + honda.model);
        System.out.println(honda.brand);
        System.out.println(honda.color);
        System.out.println(honda.price);
        honda.startCar();

        System.out.println("============================");

        Car ford = new Car();
        ford.model = 2027;
        ford.brand = "Ford";
        ford.price = 67000.0;
        ford.color = "white";
        System.out.println("Ford model is " + ford.model);
        System.out.println(ford.brand);
        System.out.println(ford.color);
        System.out.println(ford.price);
        ford.startCar();

    }

}
