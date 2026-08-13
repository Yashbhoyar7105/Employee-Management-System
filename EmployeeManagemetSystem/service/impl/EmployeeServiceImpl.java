package service.impl;

import dao.EmployeeDao;
import model.Employee;
import service.EmployeeService;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    EmployeeDao employeeDao=new EmployeeDao();

    @Override
    public void addEmployee(Employee employee) {
        int res= employeeDao.addEmployee(employee);
        if(res>0){
            System.out.println("Employee Added to the DB SuccessFully ");
        }
        else{
            System.out.println("Employee not Added to the DB  ");
        }
    }

    @Override
    public void deleteEmployee(Employee employee) {
        int res= employeeDao.deleteEmployee(employee);
        if(res>0){
            System.out.println("Employee deleted to the DB SuccessFully ");
        }
        else{
            System.out.println("Employee not deleted to the DB  ");
        }

    }

    @Override
    public void getAllEmployee() {
        List<Employee> employees=new ArrayList<>();
        for(Employee employee: employees){
             System.out.println(employee);
        }

    }

    @Override
    public void updateEmployee(Employee employee) {
        int res= employeeDao.updateEmployee(employee);
        if(res>0){
            System.out.println("Employee updated to the DB SuccessFully ");
        }
        else{
            System.out.println("Employee not updated to the DB ");
        }

    }

    @Override
    public void searchEmployeeById(Employee employee) {
        Employee resEmployee=employeeDao.searchEmployeebyId(employee);

        if (resEmployee!=null)
        {
            System.out.println("We found the Employee With ID "+ employee.getEmpId());
            System.out.println(resEmployee);
        }
        else {
            System.out.println("We cant find the employee with Id "+ employee.getEmpId()
            );
        }
    }

    @Override
    public void getAllEmployeeByDepartmentName(String deptName) {
        List<Employee> employees=employeeDao.getEmployeesInGivenDepartment(deptName);

        for(Employee employee:employees)
        {
            System.out.println(employee);
        }
    }
    }

