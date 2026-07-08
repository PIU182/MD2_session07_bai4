public class Student {

    String studentId;
    String studentName;
    int age;

    public void displayData() {
        System.out.println("Ma sinh vien: " + studentId);
        System.out.println("Ten sinh vien: " + studentName);
        System.out.println("Tuoi: " + age);
    }

    public double calculateAvgScore(double math, double physics, double chemistry) {
        return (math + physics + chemistry) / 3;
    }
}