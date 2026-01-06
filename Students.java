public class Students{
    Student[] classroom;
    int capacity;
    int numberOfStudents;

    public Students(int capacity) {
        this.capacity = capacity;
        classroom = new Student[capacity];
        numberOfStudents = 0;
        
    }

    public void addStudent(Student studentName) {
        if (studentName == null) {
            throw new IllegalArgumentException("Invalid student name");
        }
        if (this.numberOfStudents < capacity) {
            classroom[numberOfStudents++] = studentName;
        }
    }
    

    

    public static void main(String[] args) {
        Students princeton = new Students(10);

        Student Ruvah = new Student("Ruvah", 10);
         Student Meshack = new Student("Meshack", 31);
         Student Tatenda = new Student("Tatenda", 15);
         Student Olly = new Student("Olly", 12);
         Student Melody = new Student("Melody", 29);
         Student Thabile = new Student("Thabile", 9);
         Student Alexander = new Student("Alexander", 17);
         Student Fybian = new Student("Fybian", 14);
         Student Max = new Student("Max", 60);
         Student Andrew = new Student("Andrew", 36);

         princeton.addStudent(Tatenda);
         princeton.addStudent(Thabile);
         princeton.addStudent(Ruvah);
         princeton.addStudent(Meshack);
         princeton.addStudent(Olly);
         princeton.addStudent(Alexander);
         princeton.addStudent(Fybian);
         princeton.addStudent(Max);
         princeton.addStudent(Andrew);
         princeton.addStudent(Melody);
    }

  
}