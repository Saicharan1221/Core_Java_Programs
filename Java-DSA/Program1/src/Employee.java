import static java.lang.System.out;

public class Employee {
    public void displayEmployeeData(){
        out.println("Employee name is Sai Charan");
        out.println("Employee address : Hyderabad");
        out.println("Employee salary is : 40000");
    }

    public void displayEmployeesDataWithPArameter(int id , String name, double salary){
        out.println("Empployee Name :"+name);
        out.println("Empployee id :"+id);
        out.println("Empployee salary :"+salary);
    }

    public double annualSalary(double salary){
        return salary*12;

    }
    public static double  baseSalary(double salary){
        return salary;
    }
    public static void main(String[] args){

        Employee employee=new Employee();
        employee.displayEmployeeData();
        employee.displayEmployeesDataWithPArameter(101,"Saicharan",40000.0);
        employee.annualSalary(50000.0);

        Employee.baseSalary(40000.0);
    }

}
