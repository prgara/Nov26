package dec19;

public class School {

   public String studentName;
    int rollNo;
    static String schoolName = "Delhi public School";
    Student student;
    Student lastYearStudent;


    public School() {
        System.out.println("Constructor Called");
    }

    static void printDetails(){
        System.out.println(schoolName);
    }


   static  {
        System.out.println("Static block called");
    }

    {
        System.out.println("Instance block");
    }


   static class Student{
        String name;

    }

}
