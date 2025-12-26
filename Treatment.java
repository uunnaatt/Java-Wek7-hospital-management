package week7;

/**
 * Represents treatment prescribed to a patient.
 */
public class Treatment {
    private int treatmentID;
    private String type;
    private String description;

    public void updateDescription() {
        System.out.println("Description updated");
    }

    public void viewTreatmentDetails() {
        System.out.println("Treatment details");
    }
}
