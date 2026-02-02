package baitap1;

public class Student {

    private String id;
    private String name;

    static int totalStudent = 0;

    // Constructor
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        totalStudent++;
    }

    // Hiển thị thông tin sinh viên
    public void displayInfo() {
        System.out.println("Mã SV: " + id);
        System.out.println("Tên SV: " + name);
        System.out.println("------------------");
    }

    // Hiển thị tổng số sinh viên
    public static void showTotalStudent() {
        System.out.println("Tổng số sinh viên: " + totalStudent);
    }
}
