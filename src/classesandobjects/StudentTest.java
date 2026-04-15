package classesandobjects;

class Student {

    String name;
    int age;

}

public class StudentTest{

    public static void main(String[] args){

        Student s1 = new Student();

        s1.name = "chaitanya";
        s1.age = 25;

        System.out.println("Name: "+s1.name);
        System.out.println("Age: "+s1.age);
    }


}
