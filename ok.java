
class Employee {
    String name;
    int employeeId;


    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }


    void displayDetails() {
        System.out.println("Employee Details");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}


class Teacher extends Employee {
    String subject;

    Teacher(String name, int employeeId, String subject) {
        super(name, employeeId);
        this.subject = subject;
    }


    void displayDetails() {
        System.out.println("Teaching Staff Details");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Subject: " + subject);
    }
}


class AdminStaff extends Employee {
    String department;

    AdminStaff(String name, int employeeId, String department) {
        super(name, employeeId);
        this.department = department;
    }


    void displayDetails() {
        System.out.println("Administrative Staff Details");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
    }
}


public class ok {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Alice", 101, "Mathematics");
        AdminStaff admin = new AdminStaff("Bob", 201, "Accounts");

        teacher.displayDetails();
        System.out.println();

        admin.displayDetails();
    }
}