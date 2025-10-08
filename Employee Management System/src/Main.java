import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====Employee Management====");
            System.out.println("1.Add Employee");
            System.out.println("2.View All Employees");
            System.out.println("3.Update Employee");
            System.out.println("4.Delete Employee");
            System.out.println("5.Exit");
            System.out.println("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Department: ");
                    String department = sc.nextLine();
                    System.out.println("Enter Salary: ");
                    double salary = sc.nextDouble();
                    manager.addEmployee(new Employee(id,name,department,salary));
                    break;

                case 2:
                    manager.viewAll();
                    break;

                case 3:
                    System.out.println("Enter employee ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.println("Enter New Department: ");
                    String newDepartment = sc.nextLine();
                    System.out.println("Enter New Salary: ");
                    double newSalary = sc.nextDouble();
                    manager.updateEmployee(uid,newName,newDepartment,newSalary);
                    break;

                case 4:
                    System.out.println("Enter employee ID to delete: ");
                    int did = sc.nextInt();
                    manager.deleteEmployee(did);
                    break;

                case 5:
                    System.out.println("Exiting...Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again");
            }
        } while (choice !=5);
        sc.close();
    }
}
