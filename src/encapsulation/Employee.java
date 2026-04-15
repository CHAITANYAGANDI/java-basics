package encapsulation;

public class Employee {

    private String name;
    private double salary;

    public void setName(String name){

        this.name = name;
    }

    public void setSalary(double salary){

        if(salary>=0){

            this.salary = salary;
        }

        else{

            System.out.println("Invalid Salary");
        }

    }

    public String getName(){

        return name;
    }

    public double getSalary(){

        return salary;
    }

    public static void main(String[] args){

        Employee e1 = new Employee();

        e1.setName("Chaitanya");
        e1.setSalary(-1);
        System.out.println("Employee Name: "+e1.getName());
        System.out.println("Employee Salary: "+e1.getSalary());
    }



}
