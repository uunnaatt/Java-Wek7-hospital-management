package week7;

/**
 * Parent class representing a person in the hospital.
 */
public class Person {
    protected int personID;
    protected String name;
    protected int age;
    protected String gender;
    protected String address;
    protected String contactDetails;

    /**
     * Displays personal details.
     */
    public void viewPersonalDetails() {
        System.out.println(name + ", Age: " + age);
    }
}
