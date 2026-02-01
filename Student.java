class Student {
    int uid;
    String fullName;
    double score;

    Student() {
        uid = 0;
        fullName = "Unknown";
        score = 10.0;
    }

    Student(int id, String name, double s) {
        uid = id;
        fullName = name;
        score = s;
    }

    void showDetails() {
        System.out.println("ID Code: " + uid);
        System.out.println("Student: " + fullName);
        System.out.println("Final Score: " + score);
        System.out.println();
    }

    public static void main(String[] args) {
        Student st1 = new Student();
        st1.showDetails();

        Student st2 = new Student(101, "Raj", 101);
        st2.showDetails();
    }
}