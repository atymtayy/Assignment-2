public final class Student extends Human implements IStudy {
    String major;
    float gpa;
    final String id = "251317";

    public Student(int a, String n, boolean m, String maj, float g) {
        super(a, n, m);
        major = maj;
        gpa = g;
    }

    @Override
    public void whoAmI() {
        System.out.println("I'm " + name + ", I study " + major);
    }

    @Override
    public void study() {
        System.out.println(name + " studies " + major);
    }

    @Override
    public void exam() {
        System.out.println(name + " passed exam");
    }

    public final void showId() {
        System.out.println("My ID: " + id);
    }

    public float getGpa() { return gpa; }
}