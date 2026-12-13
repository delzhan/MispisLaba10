import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // === ВВОД ДАННЫХ С КЛАВИАТУРЫ ===
        System.out.print("Введите название университета: ");
        String uniName = sc.nextLine();
        System.out.print("Введите общее число сотрудников: ");
        int empCount = Integer.parseInt(sc.nextLine());

        University university = new University(uniName, empCount);

        System.out.print("\nВведите название факультета: ");
        Faculty faculty = new Faculty(sc.nextLine());
        university.addFaculty(faculty);

        System.out.print("Введите название кафедры: ");
        String depName = sc.nextLine();
        System.out.print("Введите адрес кафедры: ");
        Department department = new Department(depName, sc.nextLine());
        faculty.addDepartment(department);

        System.out.print("Введите имя декана: ");
        Dean dean = new Dean("111-222-333", sc.nextLine(), "dean@uni.ru");
        faculty.assignDean(dean);
        dean.manageFaculty();

        System.out.print("Введите имя научного сотрудника: ");
        ResearchStaff rs = new ResearchStaff("444-555-666", sc.nextLine(), "rs@uni.ru", "Машинное обучение");
        department.attachStaff(rs);

        Project project = new Project("AI Research", LocalDate.of(2024, 1, 1), LocalDate.of(2025, 12, 31));
        rs.joinProject(project, 20);

        System.out.print("Введите имя преподавателя: ");
        Lecturer lecturer = new Lecturer("777-888-999", sc.nextLine(), "lec@uni.ru", "Алгоритмы");
        department.attachStaff(lecturer);

        Course course = new Course("CS101", "Введение в программирование", 4);
        lecturer.assignCourse(course);

        AdministrativeStaff admin = new AdministrativeStaff("000-111-222", "Ольга Петровна", "admin@uni.ru");
        admin.performAdministrativeTasks();

        // === ВЫВОД ИТОГОВ ===
        System.out.println("\n========== ИТОГОВАЯ ИНФОРМАЦИЯ ==========");
        System.out.println("Университет: " + university.getName()
                + " | Всего сотрудников: " + university.calculateTotalEmployees());
        for (Faculty f : university.getFaculties()) {
            System.out.println("  Факультет: " + f.getName() + " | Декан: " + f.getDean().getName());
            for (Department d : f.getDepartments()) {
                System.out.println("    Кафедра: " + d.getName() + " (" + d.getAddress()
                        + ") | Сотрудников: " + d.getStaffCount());
            }
        }
        System.out.println("Часы научного сотрудника " + rs.getName() + ": " + rs.getWorkingHours());
        System.out.println("Курсы преподавателя " + lecturer.getName() + ": " + lecturer.getCourses().size());
        sc.close();
    }
}