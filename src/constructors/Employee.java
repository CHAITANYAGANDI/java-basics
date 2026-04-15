package constructors;

public class Employee {

    String name;
    double salary;

    Employee(String n, double s){
        name = n;
        salary = s;
    }

    void showEmployee(){

        System.out.println("Employee Name: "+name);
        System.out.println("Employee Salary: "+salary);
    }

    public static void main(String[] args){

        Employee e1 = new Employee("Chaitanya",49999.99);
        e1.showEmployee();
    }
}
