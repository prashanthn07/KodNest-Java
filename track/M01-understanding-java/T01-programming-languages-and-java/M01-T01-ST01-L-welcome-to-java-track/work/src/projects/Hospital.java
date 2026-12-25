package Projects;

public class Hospital {
    int patientId;
    String name;
    String disease;

    Hospital(int patientId, String name, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.disease = disease;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Disease: " + disease);
        System.out.println();
    }

    public static void main(String[] args) {
        Hospital h1 = new Hospital(101, "Prashanth", "Fever");
        Hospital h2 = new Hospital(102, "Rahul", "Cold");

        h1.display();
        h2.display();
    }   
}
