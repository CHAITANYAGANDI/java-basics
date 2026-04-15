package classesandobjects;

class Employee {

    String name;
    double salary;

    void showEmployee(){

        System.out.println("Employee Name: "+name);
        System.out.println("Employee Salary: "+salary);
    }

    public static void main(String[] args){

        Employee e1 = new Employee();

        e1.name = "Chaitanya";
        e1.salary = 24499.99;

        e1.showEmployee();
    }
}


