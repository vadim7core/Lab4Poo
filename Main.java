public class Main {
    public static void main(String[] args) {
        Manager m = new Manager("Andrei", 5000, 40, 5);
        Developer d = new Developer("Mihai", 4000, 28, 3);

        m.showDetails();
        System.out.println();
        d.showDetails();
    }
}
