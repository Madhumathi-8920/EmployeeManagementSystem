import java.util.Scanner;

public class EmployeeDriver {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		EmployeeService service=new EmployeeService();
		boolean flag=true;
		while(flag) {
		System.out.println("Enter 1 to insert a record");
		System.out.println("Enter 2 to update a record");
		System.out.println("Enter 3 to delete a record");
		System.out.println("Enter 4 to fetch all record");
		System.out.println("Enter 5 to exit");
		
			int enteredNum=s.nextInt();
			
			switch(enteredNum) {
			case 1:
				Employee employee=new Employee();
				System.out.println("Enter employee id");
				int id=s.nextInt();
				s.nextLine();
				employee.setId(id);
				System.out.println("Enter employee name");
				String name=s.nextLine();
				employee.setName(name);
				System.out.println("Enter employee designation");
				String job=s.nextLine();
				employee.setJob(job);
				System.out.println("Enter employee department");
				String dept=s.nextLine();
				employee.setDept(dept);
				System.out.println("Enter employee salary");
				int sal=s.nextInt();
				employee.setSalary(sal);
				
				int result=service.insert(employee);
				if(result!=0) {
					System.out.println("Record has been inserted successfully!!!");
				}
				else {
					System.out.println("Record hasn't been updated");
				}
				break;
				
			case 2:
				Employee employee1=new Employee();
				System.out.println("Enter fields to update:");
				System.out.println("Enter employee id");
				int id1=s.nextInt();
				s.nextLine();
				employee1.setId(id1);
				System.out.println("Enter employee name");
				String name1=s.nextLine();
				employee1.setName(name1);
				System.out.println("Enter employee designation");
				String job1=s.nextLine();
				employee1.setJob(job1);
				System.out.println("Enter employee department");
				String dept1=s.nextLine();
				employee1.setDept(dept1);
				System.out.println("Enter employee salary");
				int sal1=s.nextInt();
				employee1.setSalary(sal1);
				
				int result1=service.update(employee1);
				if(result1!=0) {
					System.out.println("Record has been updated successfully!!!");
				}
				else {
					System.out.println("Record hasn't been updated");
				}
				break;
				
			case 3:
				Employee employee2=new Employee();
				System.out.println("Enter the employee id to delete a specific employee record:");
				int id3=s.nextInt();
				int result2=service.delete(id3);
				
				if(result2!=0) {
					System.out.println("Record has been deleted successfully!!!");
				}
				else {
					System.out.println("Record hasn't been deleted");
				}
				break;
			
			case 4:
				service.fetch();
				System.out.println("All records have been fetched successfully!!!");
				break;
                
			case 5:
				flag=service.exit();
				System.out.println("Exited Successfully!!!");
				break;
			default:
				System.out.println("Invalid input!! Enter numbers from 1 to 5!!");
			}
		}
	}
}
