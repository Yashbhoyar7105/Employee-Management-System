package service;

import model.Employee;
import java.util.List;

public interface EmployeeService {
    void addEmployee( Employee employee);
    void deleteEmployee(Employee employee);

    void getAllEmployee();
    void updateEmployee(Employee employee);


    void searchEmployeeById(Employee employee);

    void getAllEmployeeByDepartmentName(String deptName);
}
