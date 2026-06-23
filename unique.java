public class unique {
    static int counter = 1000;
    int id;
    String name;
    unique(String name) {
        this.name = name;
        this.id = ++counter;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + id);
        System.out.println("----------------");
    }
    public static void main(String[] args) {
        unique s1 = new unique ("Ram");
        unique s2 = new unique("Sita");
        unique s3 = new unique("Hari");
        s1.display();
        s2.display();
        s3.display();
    }
}