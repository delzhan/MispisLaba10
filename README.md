# Лабораторная работа. UML-моделирование

## «Университетская информационная система»

### Описание

Реализована объектно-ориентированная модель университетской информационной системы на языке Java.

Система включает:
- иерархию сотрудников (`Employee` → `AdministrativeStaff`, `Dean`, `ResearchStaff` → `Lecturer`)
- структуру университета (`University` → `Faculty` → `Department`)
- учебные курсы (`Course`) и проекты (`Project`)
- ассоциацию `ResearchStaff` — `Project` с атрибутом `hours`

### Диаграммы

#### 1. Диаграмма классов (до реинжиниринга)

![Class Diagram](class_diagram_before.jpg)

#### 2. Диаграмма классов (после реинжиниринга)

![Class Diagram After](class_diagram_after.jpg)

#### 3. Диаграмма прецедентов (Use Case Diagram)

![Use Case Diagram](use_case_diagram.jpg)

#### 4. Диаграмма последовательностей (Sequence Diagram)

Показывает взаимодействие объектов при выполнении прецедента **Join Project**.

![Sequence Diagram](sequence_diagram.jpg)

#### 5. Диаграмма активностей (Activity Diagram)

Описывает процесс вовлечения научного сотрудника в проект.

![Activity Diagram](activity_diagram.jpg)

### Выполнение программы

Ввод данных с клавиатуры и вывод итоговой информации:

![Code Execution](code_execution.jpg)


### Структура проекта

- `src/Employee.java` — абстрактный базовый класс
- `src/AdministrativeStaff.java` — наследник Employee
- `src/Dean.java` — наследник Employee
- `src/ResearchStaff.java` — наследник Employee
- `src/Lecturer.java` — наследник ResearchStaff
- `src/University.java` — корневой класс структуры
- `src/Faculty.java` — факультет
- `src/Department.java` — кафедра
- `src/Project.java` — научный проект
- `src/Course.java` — учебный курс
- `src/Main.java` — точка входа с вводом/выводом

### Как запустить

- `javac -encoding UTF-8 *.java`
- `java Main`

### Инструменты

- Visual Paradigm Enterprise 18.1
- IntelliJ IDEA Community Edition 2024.2.1
- OpenJDK 25
