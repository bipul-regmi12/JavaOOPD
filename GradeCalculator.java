public class GradeCalculator {
    public GradeCalculator() {
        int sum = 0;
        for(int grade:grades) {
            sum += grade;
        }
        double average = (double) sum / grades.length;
        System.out.println("Average grade: " + average);
    }
}
