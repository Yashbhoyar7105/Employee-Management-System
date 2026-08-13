package service;

import model.Department;


public interface DepartmentService {
    void addDepartment(Department department);
    void deleteDepartment(Department department);

    void searchDepartment(Department department);

    void getAllDepartments();

    void getCountOfEmployeesPerDepartment();
}
