// ========================= Main.java =========================

public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[20];

        students[0] = new Student("Ivanov", "Petro", 6,
                "Male", true, "IP-11");

        students[1] = new Student("Petrenko", "Oleg", 3,
                "Male", false, "IP-12");

        students[2] = new Student("Shevchenko", "Anna", 2,
                "Female", true, "IP-13");

        students[3] = new Student("Koval", "Maria", 4,
                "Female", false, "IP-14");

        students[4] = new Student("Tkachenko", "Ivan", 6,
                "Male", true, "IP-15");

        students[5] = new Student("Bondar", "Olena", 1,
                "Female", true, "IP-16");

        students[6] = new Student("Melnyk", "Stepan", 5,
                "Male", false, "IP-17");

        students[7] = new Student("Boyko", "Andriy", 6,
                "Male", false, "IP-18");

        students[8] = new Student("Kravets", "Iryna", 3,
                "Female", true, "IP-19");

        students[9] = new Student("Savchenko", "Maksym", 2,
                "Male", true, "IP-20");

        students[10] = new Student("Lysenko", "Nazar", 6,
                "Male", true, "IP-21");

        students[11] = new Student("Moroz", "Oksana", 4,
                "Female", false, "IP-22");

        students[12] = new Student("Havrylenko", "Dmytro", 5,
                "Male", true, "IP-23");

        students[13] = new Student("Romanenko", "Sofia", 1,
                "Female", false, "IP-24");

        students[14] = new Student("Marchenko", "Artem", 6,
                "Male", true, "IP-25");

        students[15] = new Student("Yurchenko", "Olha", 2,
                "Female", true, "IP-26");

        students[16] = new Student("Polishchuk", "Vadym", 3,
                "Male", false, "IP-27");

        students[17] = new Student("Zhuk", "Kateryna", 4,
                "Female", true, "IP-28");

        students[18] = new Student("Danylchuk", "Roman", 6,
                "Male", true, "IP-29");

        students[19] = new Student("Kostenko", "Yulia", 5,
                "Female", false, "IP-30");

        // =========================
        // Виведення масиву
        // =========================

        System.out.println("INITIAL ARRAY");
        System.out.println("----------------------------");

        ArrayOperations.printArray(students);

        // =========================
        // Послідовний пошук
        // =========================

        System.out.println("\nSEARCH RESULT");
        System.out.println("----------------------------");

        Student found =
                ArrayOperations.sequentialSearch(students, "Koval");

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Student not found");
        }

        // =========================
        // Видалення студентів
        // =========================

        students = ArrayOperations.removeStudents(students);

        System.out.println("\nARRAY AFTER REMOVAL");
        System.out.println("----------------------------");

        ArrayOperations.printArray(students);

        // =========================
        // BST TREE
        // =========================

        BSTree tree = new BSTree();

        System.out.println("\nBST TREE BUILDING");
        System.out.println("----------------------------");

        for (Student student : students) {

            if (student != null) {

                tree.insert(student);

                System.out.println("\nAfter adding: "
                        + student.getGroup());

                tree.printBreadth();
            }
        }

        // =========================
        // Пошук у BST
        // =========================

        System.out.println("\nBST SEARCH");
        System.out.println("----------------------------");

        Student bstFound = tree.search("IP-22");

        if (bstFound != null) {
            System.out.println(bstFound);
        } else {
            System.out.println("Student not found");
        }
    }
}