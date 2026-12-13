import java.util.ArrayList;
import java.util.List;

public class Faculty {
	private String name;
	private List<Department> departments = new ArrayList<>();
	private Dean dean;

	public Faculty(String name) {
		this.name = name;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public Dean getDean() { return dean; }

	public void addDepartment(Department d) {
		departments.add(d);
		System.out.println("[Факультет] " + name + ": добавлена кафедра '" + d.getName() + "'");
	}

	public void assignDean(Dean d) {
		this.dean = d;
		System.out.println("[Факультет] " + name + ": декан назначен — " + d.getName());
	}

	public List<Department> getDepartments() { return departments; }
}