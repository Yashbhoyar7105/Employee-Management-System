package service.impl;

import dao.DepartmentDao;
import model.Department;
import service.DepartmentService;

import java.util.List;

public  class DepartmentServiceImpl implements DepartmentService {

    private static final DepartmentDao departmentDao=new DepartmentDao();
   @Override
    public void addDepartment(Department department){
       int res=departmentDao.addDepartment(department);

       if(res>0){
           System.out.println("Department added to DB successfully");
       }
       else{
           System.out.println("Department cannot be added to DB");
       }
   }

    @Override
    public void deleteDepartment(Department department) {
        int res= departmentDao.deleteDepartment(department);
        if(res>0){
            System.out.println("Department Deleted to DB successfully");
        }
        else {
            System.out.println("Department cabbot be deleted to DB successfully");
        }
    }

    @Override
    public void searchDepartment(Department department) {
        Department resDepartment=departmentDao.searchDeoartmentbyId(department);
        if(resDepartment!=null){
            System.out.println("We found the department with Id "+ department.getDeptId());
        }
        else{
            System.out.println("We cannot find the department with Id "+ department.getDeptId());
        }
    }

    @Override
    public void getAllDepartments() {
       List<Department> departments=departmentDao.getAllDepartment();
      for(Department department: departments){
          System.out.println(department);
      }

    }

    @Override
    public void getCountOfEmployeesPerDepartment() {
       departmentDao.getEmployeeCountPerDepartment();

    }




}