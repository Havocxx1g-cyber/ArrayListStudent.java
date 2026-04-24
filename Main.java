import java.util.ArrayList;



public class Main {

    public static void main(String[] args) {



        ArrayList<Student> students = new ArrayList<>();



        // 10 students

        students.add(new Student(105, "Zoe Carter", "Denver"));

        students.add(new Student(101, "Liam Brooks", "Aurora"));

        students.add(new Student(110, "Ava Johnson", "Boulder"));

        students.add(new Student(103, "Noah Smith", "Lakewood"));

        students.add(new Student(108, "Emma Davis", "Denver"));

        students.add(new Student(102, "Olivia Brown", "Arvada"));

        students.add(new Student(109, "Mason Lee", "Denver"));

        students.add(new Student(104, "Sophia Wilson", "Golden"));

        students.add(new Student(107, "Ethan Clark", "Thornton"));

        students.add(new Student(106, "Isabella Martinez", "Westminster"));



        System.out.println("Original List:");

        printList(students);



        // Sort by name

        SelectionSort.sort(students, new NameComparator());

        System.out.println("\nSorted by Name:");

        printList(students);



        // Sort by roll number

        SelectionSort.sort(students, new RollNoComparator());

        System.out.println("\nSorted by Roll Number:");

        printList(students);

    }



    public static void printList(ArrayList<Student> list) {

        for (Student s : list) {

            System.out.println(s);

        }

    }

}