import java.util.Comparator;

public class Student implements Comparable<Student>{
    String name;
    int age;
    char grade;

     public Student(String name, int age) {
        this.name = name;
        this.age = age;
     }

     public String toString() {
      StringBuilder res = new StringBuilder();
      res.append(this.name);
      return res.toString();
     }

     public int compareTo(Student other) {
      /*int thisStudent = this.name.length();
      int otherStudent = other.name.length();

   

      int shorter = Math.min(thisStudent, otherStudent);

      for (int i = 0; i < shorter; i++) {
         char a = this.name.charAt(i);
         char b = other.name.charAt(i);
         if (a > b) {
            return 1;
         } else if (b > a) {
             return  -1;
         }
      }
      if (thisStudent > otherStudent) return 1;
      else if (thisStudent < otherStudent) return -1;
      else return 0; */

      return this.name.compareTo(other.name);
     }

     public char getGrade() {
      return grade;
     }

     class CompareStudentsByAge implements Comparator<Student> {
      public int compare(Student a, Student b) {
         return a.age - b.age;
      }
     }

     class CompareByNameLength implements Comparator<Student> {
      public int compare(Student a, Student b) {
         return a.name.length() - b.name.length();
      }
     }

   


     

     public static void main(String[] args) {
         Student Ruvah = new Student("Ruvah", 10);
         Student Meshack = new Student("Meshack", 31);
         Student Tatenda = new Student("Tatenda", 15);
         Student Olly = new Student("Olly", 12);
         Student Melody = new Student("Melody", 29);
         Student Thabile = new Student("Thabile", 9);
         Student Alexander = new Student("Alexander", 17);
         
         Student[] students = {Ruvah, Meshack, Tatenda, Olly, Melody, Thabile, Alexander};
     }

     
}