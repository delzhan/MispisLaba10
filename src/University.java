import java.util.ArrayList;
import java.util.List;

public class University {
	private String name;
	private int numberOfEmployees;
	private List<Faculty> faculties = new ArrayList<>();

	public University(String name, int numberOfEmployees) {
		this.name = name;
		this.numberOfEmployees = numberOfEmployees;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public int getNumberOfEmployees() { return numberOfEmployees; }
	public void setNumberOfEmployees(int n) { this.numberOfEmployees = n; }

	public void addFaculty(Faculty f) {
		faculties.add(f);
		System.out.println("[Университет] " + name + ": добавлен факультет '" + f.getName() + "'");
	}

	public int calculateTotalEmployees() {
		return numberOfEmployees;
	}

	public List<Faculty> getFaculties() { return faculties; }
}