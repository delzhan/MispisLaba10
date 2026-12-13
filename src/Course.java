public class Course {
	private String uniqueNumber;
	private String name;
	private int weeklyDuration;

	public Course(String uniqueNumber, String name, int weeklyDuration) {
		this.uniqueNumber = uniqueNumber;
		this.name = name;
		this.weeklyDuration = weeklyDuration;
	}

	public String getUniqueNumber() { return uniqueNumber; }
	public void setUniqueNumber(String u) { this.uniqueNumber = u; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public int getWeeklyDuration() { return weeklyDuration; }
	public void setWeeklyDuration(int w) { this.weeklyDuration = w; }
}