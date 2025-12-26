package week7;

/**
 * Represents a doctor in the hospital.
 */
public class Doctor extends Person {
    private int doctorID;
    protected String department;

    /**
     * Views patient details.
     */
    public void seePatientDetails() {
        System.out.println("Viewing patient details");
    }

    /**
     * Prescribes treatment to a patient.
     */
    public void prescribeTreatment() {
        System.out.println("Treatment prescribed");
    }
}
