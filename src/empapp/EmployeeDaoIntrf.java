package empapp;

public interface EmployeeDaoIntrf {

    //create employee
    public void createEmployee(Employee emp);
    //show all employee
    public void  showAllEmployee();
    //show employee based on id
    public void showEmployeeBasedOnID(int id);
    //update employee
    public void updateEmployeeId(int id,int newId);
    public void updateEmployeeName(int id,String name);
    public void updateEmployeeSalary(int id,double salary);
    public void updateEmployeeAge(int id,int age);

    //delete employee
    public void deleteEmployee(int id);

}
