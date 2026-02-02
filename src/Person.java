import java.util.Calendar;

/**
 * represents a person with identifying and demographic data
 */
public class Person {

    private String firstName;
    private String lastName;
    private final String ID;
    private String title;
    private int YOB; // 1940–2010

    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        setTitle(title);
        setYOB(YOB);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }

    public void setYOB(int YOB) {
        if (YOB >= 1940 && YOB <= 2010) {
            this.YOB = YOB;
        }
    }

    /** returns "first last" */
    public String fullName() {
        return firstName + " " + lastName;
    }

    /** returns "title first last" */
    public String formalName() {
        return title + " " + fullName();
    }

    /** age using current year */
    public int getAge() {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return year - YOB;
    }

    /** age using provided year */
    public int getAge(int year) {
        return year - YOB;
    }

    /** csv export */
    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    /** json export */
    public String toJSON() {
        return "{ \"firstName\":\"" + firstName +
                "\", \"lastName\":\"" + lastName +
                "\", \"ID\":\"" + ID +
                "\", \"title\":\"" + title +
                "\", \"YOB\":" + YOB + " }";
    }

    /** xml export */
    public String toXML() {
        return "<Person>" +
                "<FirstName>" + firstName + "</FirstName>" +
                "<LastName>" + lastName + "</LastName>" +
                "<ID>" + ID + "</ID>" +
                "<Title>" + title + "</Title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }
}
