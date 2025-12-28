public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee(19, "Asfan", true, "Developer", 500000);
        Student stu = new Student(20, "Ilkham", true, "CS", 3.5f);

        Human humanEmp = new Employee(20, "Atik", true, "Manager", 400000);
        IWork worker = new Employee(18, "Beka", true, "Designer", 450000);
        IStudy learner = new Student(21, "Azamat", true, "Physics", 3.8f);

        emp.whoAmI();
        emp.work();
        emp.getMoney();
        emp.study();
        emp.exam();

        stu.whoAmI();
        stu.study();
        stu.exam();
        stu.showId();

        humanEmp.whoAmI();

        worker.work();
        worker.getMoney();
        learner.study();
        learner.exam();

        System.out.println("ID: " + stu.id);
        System.out.println("Age: " + emp.getAge());
    }
}