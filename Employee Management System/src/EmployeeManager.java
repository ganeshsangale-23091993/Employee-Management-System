import java.io.*;
import java.util.*;

public class EmployeeManager {
    private ArrayList<Employee> employees;
    private final String File_Name = "Employees.dat";

    public EmployeeManager() {
        employees = new ArrayList<>();
        loadFromFile();
    }
    public void addEmployee(Employee emp) {
        employees.add(emp);
        saveToFile();
        System.out.println("Employee added successfully!");
    }
    public void viewAll() {
        if (employees.isEmpty()) {
            System.out.println("No employee info found!");
        } else {
            employees.forEach(System.out::println);
        }
    }
    public void updateEmployee(int id,String name,String department,double salary) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(name);
                e.setDepartment(department);
                e.setSalary(salary);
                saveToFile();
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }
    public void deleteEmployee(int id) {
        Iterator<Employee> it = employees.iterator();
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.getId() == id) {
                it.remove();
                saveToFile();
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }
    private void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(File_Name))){
            out.writeObject(employees);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    private void loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(File_Name))){
            employees = (ArrayList<Employee>) in.readObject();
        } catch (Exception e) {
            employees = new ArrayList<>();
        }
    }
}
