package  dao;

import model.Department;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDao {
    private static final Connection con = DBConnection.getConnection();
    public int addDepartment(Department department){
        int res=0;
        String sql="insert into department values(?,?,?)";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setInt(1,department.getDeptId());
            preparedStatement.setString(2, department.getDeptName());
            preparedStatement.setString(3, department.getDeptLocation());
            res=preparedStatement.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return res ;
    }
    public int deleteDepartment(Department department){
        int deptId=department.getDeptId();
        int res=0;

        String sql="delete from department where dept_id=?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setInt(1,deptId);
            res=preparedStatement.executeUpdate();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return res;

    }
    public Department searchDeoartmentbyId(Department department){
        int deptId=department.getDeptId();
        Department resDepartment=null;
        String sql="select * from department where dept_id=?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setInt(1,deptId);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                resDepartment =new Department();
                resDepartment.setDeptId(resultSet.getInt("dept_id"));
                resDepartment.setDeptName(resultSet.getString("dept_name"));
                resDepartment.setDeptLocatipon(resultSet.getString("location"));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return resDepartment;
    }
    public List<Department> getAllDepartment(){
        List<Department> departments=new ArrayList<>();

        String sql="select* from department";
        try{
            Statement statement= con.createStatement();
            ResultSet resultSet=statement.executeQuery(sql);

            while(resultSet.next()){
                departments.add(new Department(
                        resultSet.getInt("depr_id"),
                        resultSet.getString("dept_name"),
                        resultSet.getString("loaction")
                )) ;
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return departments;
    }

    public void getEmployeeCountPerDepartment(){
        String sql="SELECT d.dept_name , count(*) as totol_employees FROM department d INNER JOIN  employee e ON d.dept_id = e.dept_id group by d.dept_name; ";
        try{
            Statement statement=con.createStatement();
            ResultSet resultSet= statement.executeQuery(sql);
            System.out.println("Department Name ===========TotalEmployees ");
            while(resultSet.next()){
               System.out.println(resultSet.getString(1)+"=========="+resultSet.getInt(2));
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }


}
