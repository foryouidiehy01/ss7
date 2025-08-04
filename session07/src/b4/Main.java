package b4;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        studentList.add(new Student("An", 20, "A1", 7.5));
        studentList.add(new Student("Bình", 21, "A2", 8.2));
        studentList.add(new Student("Cường", 19, "A1", 5.6));
        studentList.add(new Student("Dũng", 22, "A3", 9.0));
        studentList.add(new Student("Hà", 20, "A2", 6.8));

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập điểm trung bình tối thiểu (min): ");
        double min = scanner.nextDouble();
        System.out.print("Nhập điểm trung bình tối đa (max): ");
        double max = scanner.nextDouble();

        System.out.println("\nDanh sách sinh viên có điểm trong khoảng " + min + " - " + max + ":");
        boolean found = false;
        for (Student student : studentList) {
            if (student.getAvgScore() >= min && student.getAvgScore() <= max) {
                student.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có sinh viên nào thỏa mãn điều kiện.");
        }

        scanner.close();
    }
}
