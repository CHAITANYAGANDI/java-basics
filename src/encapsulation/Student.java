package encapsulation;

public class Student {

    private String name;
    private int age;

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){

        if(age>=0){
            this.age = age;

        }

        else{

            System.out.println("Invalid Age");
        }
    }

    public String getName(){

        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args){

        Student s1 = new Student();
        s1.setName("Chaitanya");
        s1.setAge(26);
        System.out.println("Student Name: "+s1.getName());
        System.out.println("Student Age: "+s1.getAge());
    }
}
