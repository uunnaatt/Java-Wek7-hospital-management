package week7;

/**
 * Represents a patient in the hospital.
 */
public class Patient extends Person {
    private int patientID;

    /**
     * Books an appointment with a doctor.
     */
    public void bookAppointment() {
        System.out.println("Appointment booked");
    }
}
