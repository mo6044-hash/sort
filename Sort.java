import java.util.Comparator;


public class Sort<T> {
    T[] t;
    int capacity;
    int size;
    public Sort(int capacity) {
        this.capacity = capacity;
        t = (T[]) new Object[capacity];
        size = 0;
    }
    private void swap(int i, int j, T[] t) {
        T temp = t[j];
        t[j] = t[i];
        t[i] = temp;   
    }

    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null values not allowed");
        }
        if (size < capacity) {
            t[size] = element;
            size++;
        } 
    }

    public void selectionSort(T[] t, Comparator<T> c) {
        int n = t.length;
        for (int i = 0; i < n; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (c.compare(t[minIdx], t[j]) > 0) swap(minIdx, j, t);
            }
        }
    }

    public static <K> void mergeSort(K[] array, Comparator<K> c) {
        int n = array.length;
        if (n <= 1) return; // Base case
        int mid = n / 2;

        K[] left = (K[]) new Object[mid];
        K[] right = (K[]) new Object[n - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = array[i];
        }
        for (int i = mid; i < n; i++) {
            right[i - mid] = array[i];
        }

        mergeSort(left, c);
        mergeSort(right, c);
        merge(array, left, right, c);
    }

    private static  <K> void merge(K[] array, K[] leftArray, K[] rightArray, Comparator<K> c) {
        int left = 0;
        int right = 0;
        int i = 0;

        while (left < leftArray.length && right < rightArray.length) {
            K smaller;
            if (c.compare(leftArray[left], rightArray[right]) < 0) {
                 smaller = leftArray[left];
                 array[i] = smaller;
                 left++;
                 i++;
            } else {
                smaller =  rightArray[right];
                array[i] = smaller; 
                right++;
                i++;
            }
        }
        while (left < leftArray.length) {
            array[i++] = leftArray[left++];
        }
        
        while (right < rightArray.length) {
            array[i++] = rightArray[right++];
        }
    }

    public String toString() {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < size; i++) {
            res.append(t[i].toString()).append(", ");
        }

        return res.toString();
    }

    public static  class ByName implements Comparator<Student> {
        public int compare(Student a, Student b) {
            return a.name.compareTo(b.name);
        }
    }
    public static class ByAge implements Comparator<Student> {
        public int compare(Student a, Student b) {
           return a.age - b.age;
        }
       }
  
    public static class ByNameLength implements Comparator<Student> {
        public int compare(Student a, Student b) {
           return a.name.length() - b.name.length();
        }
       }

    public static void main(String[] args) {
        
        Student Ruvah = new Student("Ruvah", 20);
         Student Meshack = new Student("Meshack", 21);
         Student Tatenda = new Student("Tatenda", 21);
         Student Olly = new Student("Olly", 19);
         Student Melody = new Student("Melody", 18);
         Student Thabile = new Student("Thabile", 22);
         Student Alexander = new Student("Alexander", 17);

         Student[] school = new Student[7];
         school[0] = Ruvah;
         school[1] = Meshack;
         school[2] = Tatenda;
         school[3] = Olly;
         school[4] = Melody;
         school[5] = Thabile;
         school[6] = Alexander;

         Sort<Student> s1 = new Sort<>(7);
         
         
         
         for (int i = 0; i < school.length; i++) {
            s1.add(school[i]);
         }
         System.out.println(s1.toString());

         ByName name = new ByName();
         ByNameLength length = new ByNameLength();
         ByAge age = new ByAge();


         //byname
         Sort.mergeSort(school, name);
         Sort<Student> s2 = new Sort<>(7);
         for (int j = 0; j < school.length; j++) {
            s2.add(school[j]);
         }

         System.out.println(s2.toString());

         //byage
         Sort.mergeSort(school, age);
         Sort<Student> s3 = new Sort<>(7);
         for (int k = 0; k < school.length; k++) {
            s3.add(school[k]);
         }
         System.out.println(s3.toString());

         //bynamelength
         Sort.mergeSort(school, length);
         Sort<Student> s4 = new Sort<>(7);
         for (int l = 0; l < school.length; l++) {
            s4.add(school[l]);
         }
         System.out.println(s4.toString());

    }
}