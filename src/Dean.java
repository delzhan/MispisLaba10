public class Dean extends Employee {

	public Dean(String socialSecurityNumber, String name, String email) {
		super(socialSecurityNumber, name, email);
	}

	public void manageFaculty() {
		System.out.println("[Декан] " + getName() + " руководит факультетом.");
	}
}