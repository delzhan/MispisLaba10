import java.util.ArrayList;
import java.util.List;

public class Department {
	private String name;
	private String address;
	private List<ResearchStaff> staff = new ArrayList<>();

	public Department(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }

	public void attachStaff(ResearchStaff rs) {
		staff.add(rs);
		System.out.println("[Кафедра] " + name + ": прикреплён сотрудник " + rs.getName());
	}

	public int getStaffCount() { return staff.size(); }
}