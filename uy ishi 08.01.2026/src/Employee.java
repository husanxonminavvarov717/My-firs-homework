public class Employee extends Person {
    double salary;

    Employee(String name,int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    void displayInfo() {
        System.out.println("Ism: " + name);
        System.out.println("Yosh: " + age);
        System.out.println("Ish haqi: " + salary);
    }
}
