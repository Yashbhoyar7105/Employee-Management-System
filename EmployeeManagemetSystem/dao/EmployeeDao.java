package dao;

import model.Employee;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {
    private static final Connection con = DBConnection.getConnection();
    public int addEmployee(Employee employee){
        int res=0;
        String sql="insert into employee values(?,?,?,?)";
        try{
            PreparedStatement preparedStatement= con.prepareStatement(sql);
            preparedStatement.setInt(1,employee.getEmpId());
            preparedStatement.setString(2,employee.getEmpName());
            preparedStatement.setDouble(3,employee.getSalary());
            preparedStatement.setInt(4,employee.getDeptId());
            res= preparedStatement.executeUpdate();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return res;

    }
    public int deleteEmployee(Employee employee){
        int res=0;
        String sql="delete from employee where emp_id=?";
        try{
            PreparedStatement preparedStatement= con.prepareStatement(sql);
            preparedStatement.setInt(1,employee.getEmpId());
            res= preparedStatement.executeUpdate();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return res;
    }
    public List<Employee> getAllEmployee(){
        List<Employee> employees=new ArrayList<>();
        String sql="select* from employee";
        try{
            Statement statement=con.createStatement();
            ResultSet resultSet=statement.executeQuery(sql);
            while (resultSet.next()){
                employees.add(new Employee(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getDouble(3),
                        resultSet.getInt(4)
                )) ;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return employees;
    }
    public int updateEmployee(Employee employee){
        int res=0;
        String sql="update employee set emp_name=?, salary=?, dept_id=?, where emp_id=?";
        try {
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setString(1,employee.getEmpName());
            preparedStatement.setDouble(2,employee.getSalary());
            preparedStatement.setInt(3,employee.getDeptId());
            preparedStatement.setInt(4,employee.getEmpId());
            res=preparedStatement.executeUpdate();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return res;
    }
    public Employee searchEmployeebyId(Employee employee){
        Employee resEmployee=null;
        String sql="select* from employee where emp_id=?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setInt(1,employee.getEmpId());
            ResultSet resultSet=preparedStatement.executeQuery();

            if(resultSet.next()){
                resEmployee=new Employee(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getDouble(3),
                        resultSet.getInt(4)
                );
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return resEmployee;
    }
    public List<Employee>  getEmployeesInGivenDepartment(String deptName)
    {
        List<Employee> employees=new ArrayList<>();
        String sql="SELECT e.emp_id , e.emp_name , e.salary, e.dept_id from employee e inner join department d on e.dept_id = d.dept_id where d.dept_name = ? ";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setString(1,deptName);
            ResultSet resultSet= preparedStatement.executeQuery();
            while (resultSet.next())
            {
                employees.add(
                        new Employee(
                                resultSet.getInt(1),
                                resultSet.getString(2),
                                resultSet.getDouble(3),
                                resultSet.getInt(4)
                        )
                );
            }
        }catch (SQLException ex)
        {
            System.out.println(ex.getMessage());
        }
        return employees;
    }

}
