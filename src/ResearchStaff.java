import java.util.HashMap;
import java.util.Map;

public class ResearchStaff extends Employee {
	private String areaOfResearch;
	// Атрибут ассоциации "hours" хранится здесь: проект -> часы
	private Map<Project, Integer> projectHours = new HashMap<>();

	public ResearchStaff(String socialSecurityNumber, String name, String email, String areaOfResearch) {
		super(socialSecurityNumber, name, email);
		this.areaOfResearch = areaOfResearch;
	}

	public String getAreaOfResearch() { return areaOfResearch; }
	public void setAreaOfResearch(String a) { this.areaOfResearch = a; }

	public void joinProject(Project p, int hours) {
		projectHours.put(p, hours);
		System.out.println("[Науч. сотрудник] " + getName() + " вовлечён в проект '"
				+ p.getName() + "' на " + hours + " ч.");
	}

	public int getWorkingHours() {
		int total = 0;
		for (int h : projectHours.values()) total += h;
		return total;
	}
}