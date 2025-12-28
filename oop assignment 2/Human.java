public abstract class Human {
    protected int age;
    protected String name;
    protected boolean male;

    public Human(int a, String n, boolean m) {
        age = a;
        name = n;
        male = m;
    }

    public abstract void whoAmI();

    public void sayHi() {
        System.out.println("Hi, I'm " + name);
    }

    public int getAge() { return age; }
    public String getName() { return name; }
}