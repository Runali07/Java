import java.util.Scanner;
public class EmployeeaManagement{
  public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.print("Enter number of employees: ");
    int n= sc.nextInt();
    sc.nextLine();
    String[]empld=new String[n];
    String[]empName=new String[n];
    String[]depName=new String[n];
    String[]empDes=new String[n];
    String[]dateJoin=new String[n];
    double[]basic=new double[n];
    double[]hra=new double[n];
    double[]it=new double[n];
    char[]dresscode=new char[n];
    for(int i=0;i<n;i++){
      System.err.println("\nEnter details of Employees"+(i+1));
      System.out.print("Employee ID: ");
      empld[i]=sc.nextLine();
      System.out.print("Employee Name: ");
      empName[i]=sc.nextLine();
      System.out.print("Department name: ");
      depName[i]=sc.nextLine();
      System.out.print("Designation code(e/c/k/r/m): ");
      dresscode[i]=sc.nextLine().charAt(0);
      System.out.print("Date of joining(dd-mm-yy): ");
      dateJoin[i]=sc.nextLine();
      System.out.print("Basic Salary: ");
      basic[i]=sc.nextDouble();
      System.out.print("HRA: ");
      hra[i]=sc.nextDouble();
      System.out.print("Income Tax: ");
      it[i]=sc.nextDouble();
      sc.nextLine();
    }
    System.out.printf("%-10s%-15s%-20s%-20s%-10s%-10s\n", "EmpID", "Name", "Dept", "Designation", "DA", "Salary");
    for(int i=0;i<n;i++){
      String designation=" ";
      double da=0;
      switch(dresscode[i]){
        case'e':
        designation="Engineer";
        da=20000;
        break;
        case'c':
        designation="Consultant";
        da=32000;
        break;
        case'k':
        designation="Clerk";
        da=12000;
        break;
        case 'r':
          designation="Receptionist";
          da=15000;
          break;
          case 'm':
            designation="Manager";
            da=40000;
            default:
              designation="Unknown";
              da=0;
      }
      double Salary =basic[i]+hra[i]+da-it[i];
      System.out.printf("%-10s%-15s%-20s%-15s%-10.2f%-10.2f\n",empld[i],empName[i],depName[i],designation,da,Salary);

    }
  }
}