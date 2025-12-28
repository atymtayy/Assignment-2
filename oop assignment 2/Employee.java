public class Employee extends Human implements IWork, IStudy {
    String job;
    float salary;

    public Employee(int a, String n, boolean m, String j, float s) {
        super(a, n, m);
        job = j;
        salary = s;
    }

    @Override
    public void whoAmI() {
        System.out.println("I'm " + name + ", I work as " + job);
    }

    @Override
    public void work() {
        System.out.println(name + " is working");
    }

    @Override
    public void getMoney() {
        System.out.println(name + " got salary: " + salary);
    }

    @Override
    public void study() {
        System.out.println(name + " studies for job");
    }

    @Override
    public void exam() {
        System.out.println(name + " passed work exam");
    }

    public String getJob() { return job; }
}