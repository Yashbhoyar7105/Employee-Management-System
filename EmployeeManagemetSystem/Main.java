
import model.Department;
import model.Employee;
import service.DepartmentService;
import service.EmployeeService;
import service.impl.DepartmentServiceImpl;
import service.impl.EmployeeServiceImpl;
import java.util.Scanner;

public class Main {

    private  static final  DepartmentService departmentService= new DepartmentServiceImpl();
    private  static final EmployeeService employeeService = new EmployeeServiceImpl();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        while (true)
        {
            System.out.println("Enter the choice ");
            System.out.println("1 ---> Add Department ");
            System.out.println("2 ---> Delete Department ");
            System.out.println("3 ---> Search Department ");
            System.out.println("4 ---> Get all Departments ");
            System.out.println("5 -----> Add Employee ");
            System.out.println("6 -----> Delete Employee");
            System.out.println("7 -----> Get All Employee ");
            System.out.println("8 -----> Update Employee ");
            System.out.println("9 ------> Search Employee");
            System.out.println("10 -----> Get Employees By Department ");
            System.out.println("11 ------> Get Employee Count Per Department");

            int choice =sc.nextInt();

            if(choice==1)
            {
                try {

                    System.out.println("Enter the Department ID ");
                    int deptId = sc.nextInt();
                    System.out.println("Enter the Department Name ");
                    String deptName = sc.next();
                    System.out.println("Enter the Department Location ");
                    String deptLocation = sc.next();
                    departmentService.addDepartment(new Department(deptId, deptName, deptLocation));
                }catch (Exception ex)
                {
                    System.out.println(ex.getMessage());
                }
            }
            else if(choice ==2)
            {
                System.out.println("Enter the department ID ");
                int deptId=sc.nextInt();
                Department department=new Department();
                department.setDeptId(deptId);

                departmentService.deleteDepartment(department);
            }
            else if (choice==3) {
                System.out.println("Enter the Department ID ");
                int deptId=sc.nextInt();
                Department department=new Department();
                department.setDeptId(deptId);
                departmentService.searchDepartment(department);

            } else if (choice==4) {
                departmentService.getAllDepartments();
            }
            else if(choice==5)
            {
                System.out.println("Enter the  Employee ID ");
                int empId=sc.nextInt();
                System.out.println("Enter the Employee Name ");
                String empName=sc.next();
                System.out.println("Enter the Employee Salary ");
                double salary=sc.nextDouble();
                System.out.println("Enter the Department Id ");
                int deptId=sc.nextInt();
                Employee employee=new Employee(empId,empName,salary,deptId);
                employeeService.addEmployee(employee);

            }
            else if(choice==6)
            {
                System.out.println("Enter the employee ID ");
                int empId=sc.nextInt();
                Employee employee=new Employee();
                employee.setEmpId(empId);
                employeeService.deleteEmployee(employee);
            }
            else if(choice==7)
            {
                employeeService.getAllEmployee();
            }
            else if(choice==8)
            {
                System.out.println("Enter the employee Id ");
                int empId=sc.nextInt();
                System.out.println("Enter the Details Name , Salary , DeptId");
                String empName=sc.next();
                Double salary=sc.nextDouble();
                int deptId=sc.nextInt();

                Employee employee=new Employee(empId,empName,salary,deptId);

                employeeService.updateEmployee(employee);
            } else if (choice==9) {
                System.out.println("Enter the employee Id");
                int empId=sc.nextInt();
                Employee employee=new Employee();
                employee.setEmpId(empId);

                employeeService.searchEmployeeById(employee);
            } else if (choice==10) {
                System.out.println("Enter the department Name ");
                String deptName=sc.next();
                employeeService.getAllEmployeeByDepartmentName(deptName);
            } else if (choice==11) {
                departmentService.getCountOfEmployeesPerDepartment();
            }

            System.out.println("Want to continue Y/N");
            String c=sc.next();
            if(c.equalsIgnoreCase("N"))
            {
                break;
            }
        }
    }
}