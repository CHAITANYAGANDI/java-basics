package constructors;

public class Student {

    String name;
    int age;

    Student(String a, int b){
        name = a;
        age = b;
    }

    public static void main(String[] args){

        Student s1 = new Student("chaitanya",26);
        System.out.println("Student Name: "+s1.name);
        System.out.println("Student Age: "+s1.age);
    }
}
