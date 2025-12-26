package week7;

public class HospitalMain {

    public static void main(String[] args) {

        // Create Patient
        Patient patient = new Patient();
        patient.name = "Ram";
        patient.age = 25;

        // Create Doctor
        Doctor doctor = new Doctor();
        doctor.name = "Dr. Sharma";
        doctor.department = "Cardiology";

        // Patient books appointment
        patient.bookAppointment();

        // Doctor sees patient and prescribes treatment
        doctor.seePatientDetails();
        doctor.prescribeTreatment();

        // Create Appointment
        Appointment appointment = new Appointment();
        appointment.viewAppointmentDetails();

        // Create Treatment
        Treatment treatment = new Treatment();
        treatment.viewTreatmentDetails();

        System.out.println("Hospital Management System Running Successfully");
    }
}
