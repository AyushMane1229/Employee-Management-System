package empapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      String name;
      int id;
      int newId;
      double salary;
      int age;
      int ch1;
      EmployeeDaoIntrf dao = new EmployeeDaoImpl();
      System.out.println("----------------------------- Welcome To Employee Management Application -----------------------------");
      Scanner sc = new Scanner(System.in);
      do{
          System.out.println(
                          "1. Add Employee\n"+
                          "2. Show All Employee\n"+
                          "3. Show Employee Based On ID \n"+
                          "4. Update The Employee\n"+
                          "5. Delete The Employee\n"+
                          "6. Exit\n"
          );
          System.out.println("Enter Choice:");
          int ch = sc.nextInt();
          switch (ch){
              case 1:
                  Employee emp = new Employee();
                  System.out.println("Enter ID:");
                  id = sc.nextInt();
                  System.out.println("Enter Name:");
                  sc.nextLine();
                  name = sc.nextLine();
                  System.out.println("Enter Salary:");
                  salary = sc.nextDouble();
                  System.out.println("Enter Age:");
                  age = sc.nextInt();
                  emp.setId(id);
                  emp.setName(name);
                  emp.setSalary(salary);
                  emp.setAge(age);
                  dao.createEmployee(emp);
                  break;
              case 2:
                  dao.showAllEmployee();
                  break;
              case 3:
                  System.out.println("Enter ID TO Show The Details:");
                  int empid= sc.nextInt();
                  dao.showEmployeeBasedOnID(empid);
                  break;
              case  4:
                  System.out.println("Enter ID To Update The Details:");
                  int empid1= sc.nextInt();
                  do {
                      System.out.println(
                              "1. Update ID \n" +
                                      "2. Update Name\n" +
                                      "3. Update Salary\n" +
                                      "4. Update Age \n" +
                                      "5. Exit\n"
                      );
                      System.out.println("Enter Choice:");
                       ch1 = sc.nextInt();
                      switch (ch1) {
                          case 1:
                              System.out.println("Enter The New ID:");
                              newId = sc.nextInt();
                              dao.updateEmployeeId(empid1, newId);
                              empid1 = newId;
                              break;
                          case 2:
                              System.out.println("Enter The New Name:");
                              sc.nextLine();
                              name = sc.nextLine();
                              dao.updateEmployeeName(empid1, name);
                              break;
                          case 3:
                              System.out.println("Enter The New Salary:");
                              salary = sc.nextDouble();
                              dao.updateEmployeeSalary(empid1, salary);
                              break;
                          case 4:
                              System.out.println("Enter The New Age:");
                              age = sc.nextInt();
                              dao.updateEmployeeAge(empid1, age);
                              break;
                          case 5:
                              System.out.println("Exiting...");
                              break;
                          default:
                              System.out.println("Enter Valid Choice !");
                              break;
                      }

                  } while (ch1 != 5) ;
                  break;
              case 5:
                  System.out.println("Enter The ID TO Delete:");
                  id=sc.nextInt();
                  dao.deleteEmployee(id);
                  break;
              case 6:
                  System.out.println("Thank You For Using Our Application");
                  System.exit(0);
              default:
                  System.out.println("Enter Valid Choice !");
                  break;
          }

      }while(true);
    }
}