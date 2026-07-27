class Patient {
    private String patientName;
    private int patientId;
    private int patientAge;
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    public String getPatientName() {
        return patientName;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
    public int getPatientId() {
        return patientId;
    }
    public void setPatientAge(int patientAge) {
        this.patientAge = patientAge;
    }
    public int getPatientAge() {
        return patientAge;
    }
}
public class Mainhospital {
    public static void main(String[] args) {
        Patient patient1 = new Patient();
        patient1.setPatientName("Ganga");
        patient1.setPatientId(1234);
        patient1.setPatientAge(30);

        System.out.println("Patient Name: " + patient1.getPatientName());
        System.out.println("Patient ID: " + patient1.getPatientId());
        System.out.println("Patient Age: " + patient1.getPatientAge());

    }
}   