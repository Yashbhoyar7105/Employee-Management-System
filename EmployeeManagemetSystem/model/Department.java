package model;

public class Department {
    private int deptId;
    private String deptName;
    private String deptLocatipon;

    public  Department(){}
    public Department(int deptId, String deptName, String deptLocation){
        this.deptId=deptId;
        this.deptName=deptName;
        this.deptLocatipon=deptLocation;
    }
    public int getDeptId(){
        return deptId;
    }
    public void setDeptId(int deptId){
        this.deptId=deptId;
    }
    public String getDeptName(){
        return  deptName;
    }
    public void setDeptName(String deptName){
        this.deptName=deptName;
    }
    public String getDeptLocation(){
        return deptLocatipon;
    }
    public void setDeptLocatipon(String deptLocatipon){
        this.deptLocatipon=deptLocatipon;
    }

   @Override
    public  String toString(){
        return "Department{"+
                "deptId="+deptId +
                ", deptName="+deptName+
                ", deptLocation=" + deptLocatipon +
                "}";

   }
}
