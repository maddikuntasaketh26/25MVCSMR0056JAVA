package labprograms.stackHeapDemo02;
class Employee{

    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display(){
        System.out.println("ID:"+id);
        System.out.println("Name:" +  name);
        System.out.println("salary:" + salary);
        System.out.println("-------------------------------------------------------------------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {


        Employee e1 = new Employee(1, "raju", 20000);
        Employee e2 = new Employee(2, "ravi", 4000);
        Employee e3 = new Employee(3, "kiran", 40000);
        e1.display();
        e2.display();
        e3.display();

    }
}

