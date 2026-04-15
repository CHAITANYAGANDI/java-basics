package thiskeyword;

public class Student {

    String name;
    int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }



    public static void main(String[] args){

        Student s1 = new Student("Chaitanya",26);
        System.out.println("Student Name: "+s1.name);
        System.out.println("Student Age: "+s1.age);
    }
}
