class Hospital {
    public String hospitalName = "City Hospital";
    private int patientAge = 25;
    protected String doctorName = "Dr. Khan";
    String department = "Cardiology";

    public void showPatient() {
        System.out.println("Patient Age: " + patientAge);
    }
}

class Doctor extends Hospital {
    void display() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        Doctor d = new Doctor();

        d.display();
        d.showPatient();
    }
}
