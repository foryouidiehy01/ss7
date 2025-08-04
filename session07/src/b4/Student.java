package b4;

public class Student {
    private String name;
    private int age;
    private String studentClass;
    private double avgScore;


    public Student(String name, int age, String studentClass, double avgScore) {
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
        this.avgScore = avgScore;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public void display() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Lớp: " + studentClass);
        System.out.println("Điểm trung bình: " + avgScore);
        System.out.println("-----------------------------");
    }
}
