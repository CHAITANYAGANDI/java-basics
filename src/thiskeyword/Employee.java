package thiskeyword;

public class Employee {

    String name;
    double salary;

    Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    void showEmployee(){

        System.out.println("Employee Name: "+this.name);
        System.out.println("Employee Salary: "+this.salary);
    }

    public static void main(String[] args){

        Employee e1 = new Employee("Chaitanya",49999.99);
        e1.showEmployee();
    }
}
