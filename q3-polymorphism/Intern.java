// Kofi Acheampong | Student ID: 22475964 | Question 3
public class Intern extends Employee {

    private static final double STIPEND = 1200;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // Pay is inherited from Employee; only the role label changes.
    @Override
    public String getRole() {
        return "Intern";
    }
}
