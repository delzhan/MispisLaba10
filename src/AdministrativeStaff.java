public class AdministrativeStaff extends Employee {

	public AdministrativeStaff(String socialSecurityNumber, String name, String email) {
		super(socialSecurityNumber, name, email);
	}

	public void performAdministrativeTasks() {
		System.out.println("[Админ. персонал] " + getName() + " выполняет административные задачи.");
	}
}