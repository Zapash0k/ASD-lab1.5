public class Student {

    private String surname;
    private String name;
    private int course;
    private String gender;
    private boolean hostel;
    private String group;

    public Student(String surname, String name,
                   int course, String gender,
                   boolean hostel, String group) {

        this.surname = surname;
        this.name = name;
        this.course = course;
        this.gender = gender;
        this.hostel = hostel;
        this.group = group;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public String getGender() {
        return gender;
    }

    public boolean isHostel() {
        return hostel;
    }

    public String getGroup() {
        return group;
    }

    @Override
    public String toString() {
        return "Student{" +
                "surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", course=" + course +
                ", gender='" + gender + '\'' +
                ", hostel=" + hostel +
                ", group='" + group + '\'' +
                '}';
    }
}