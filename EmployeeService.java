import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeService {
	private static String user="postgres";
	private static String pswd="123";
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static Connection conn;
	static{
		try {
			Class.forName("org.postgresql.Driver");
			conn=DriverManager.getConnection(url,user,pswd);
		}
		catch(SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public int insert(Employee employee) {
		int result=0;
		String sql="insert into employee values (?,?,?,?,?)";
		try {
			PreparedStatement stmt=conn.prepareStatement(sql);
			stmt.setInt(1,employee.getId());
			stmt.setString(2,employee.getName());
			stmt.setString(3,employee.getJob());
			stmt.setString(4,employee.getDept());
			stmt.setInt(5,employee.getSalary());
			result=stmt.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public int update(Employee e) {
		int result=0;
		String sql="update employee set name=?,job=?,dept=?,sal=? where id=?";
		try {
			PreparedStatement stmt=conn.prepareStatement(sql);
			stmt.setString(1,e.getName());
			stmt.setString(2, e.getJob());
			stmt.setString(3,e.getDept());
			stmt.setInt(4,e.getSalary());
			stmt.setInt(5,e.getId());
			result=stmt.executeUpdate();
		}
		catch(SQLException s) {
			s.printStackTrace();
		}
		return result;
	}
	
	public int delete(int id) {
		String sql="delete from employee where id=?";
		int result=0;
		try {
			PreparedStatement stmt=conn.prepareStatement(sql);
			stmt.setInt(1,id);
			result=stmt.executeUpdate();
		}
		catch(SQLException s) {
			s.printStackTrace();
		}
		return result;
	}
	
	public void fetch() {
		String sql="select * from employee";
		try {
			PreparedStatement stmt=conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public boolean exit() {
		return false;
	}
}
