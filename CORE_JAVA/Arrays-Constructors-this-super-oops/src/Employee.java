public class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name){
        this.id=id;
        this.name=name;
        this.salary=15000;
    }
    Employee(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary =salary;
    }

    void showDetails(){
        System.out.println("Name:" + name);
        System.out.println("id:" + id);
        System.out.println("Salary:" + salary);
    }
}
