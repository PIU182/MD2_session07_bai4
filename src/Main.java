public class Main {
    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.studentId = "SV001";
        student1.studentName = "Nguyen Van A";
        student1.age = 20;

        student2.studentId = "SV002";
        student2.studentName = "Tran Thi B";
        student2.age = 19;

        student1.displayData();
        student2.displayData();

        System.out.printf("Diem trung binh student1: %.2f", student1.calculateAvgScore(8.5, 7.5, 9.0));
    }
}