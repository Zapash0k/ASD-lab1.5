public class ArrayOperations {

    // Послідовний пошук
    public static Student sequentialSearch(Student[] array,
                                           String surname) {

        for (Student student : array) {

            if (student != null &&
                    student.getSurname().equalsIgnoreCase(surname)) {

                return student;
            }
        }

        return null;
    }

    // Видалення студентів-чоловіків 6 курсу з гуртожитку
    public static Student[] removeStudents(Student[] array) {

        Student[] result = new Student[array.length];

        int index = 0;

        for (Student student : array) {

            if (student != null) {

                boolean remove =
                        student.getGender().equalsIgnoreCase("Male")
                                && student.getCourse() == 6
                                && student.isHostel();

                if (!remove) {
                    result[index++] = student;
                }
            }
        }

        return result;
    }

    // Виведення масиву
    public static void printArray(Student[] array) {

        for (Student student : array) {

            if (student != null) {
                System.out.println(student);
            }
        }
    }
}