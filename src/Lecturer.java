import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchStaff {
	private List<Course> courses = new ArrayList<>();

	public Lecturer(String socialSecurityNumber, String name, String email, String areaOfResearch) {
		super(socialSecurityNumber, name, email, areaOfResearch);
	}

	public void assignCourse(Course c) {
		courses.add(c);
		System.out.println("[Преподаватель] " + getName() + " назначен на курс '" + c.getName() + "'.");
	}

	public List<Course> getCourses() { return courses; }
}