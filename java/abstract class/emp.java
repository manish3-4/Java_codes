import java.util.Scanner;
public class emp {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String name, performance;
        name = s.nextLine();
        performance = s.nextLine();
        int emp_id, salary;
        emp_id = s.nextInt();
        salary = s.nextInt();

        HR h = new HR(salary, emp_id, name, performance);
        h.commonEmpDetails();
        h.confidentialDetails();
        s.close();
    }
    
}

abstract class EmployeeDetails {
    private int emp_id;
    private String name;
    
    public EmployeeDetails(String name, int emp_id)
    {
        this.name = name;
        this.emp_id = emp_id;
    }

    public void commonEmpDetails(){
        System.out.println("Name = " +name+"\nEmp_id = "+emp_id);

    }

    abstract void confidentialDetails();

    
}

class HR extends EmployeeDetails {
    public int salary;
    public String performance;

    public HR(int salary, int emp_id, String name, String performance)
    {
        super(name, emp_id);
        this.salary = salary;
        this.performance = performance;
    }

    void confidentialDetails(){
        System.out.println("Salary = "+salary+"\nPerformance = "+performance);
    }

    
}

