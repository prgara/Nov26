package dec19;

import java.util.LinkedList;

public class CounterMain {

    public static void main(String[] args) {
        Counter counter = new Counter();
        Counter counter1 = new Counter();
        Counter counter2 = new Counter();

        System.out.println(counter.count);
        System.out.println(counter.count);



        System.out.println(School.schoolName);
         School.schoolName = "DPS";
        School.printDetails();
        School school = new School();

         school.studentName = "Raj";

        School.Student student = new School.Student();
        student.name = "mohit";
        System.out.println(student.name);

    }
}
