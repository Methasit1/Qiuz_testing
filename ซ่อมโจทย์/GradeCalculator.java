public class GradeCalculator {

    public double calculateTotal(double classwork, double exam) {
        if (classwork < 0.0 || classwork > 60.0) {
            throw new IllegalArgumentException();
        }
        if (exam < 0.0 || exam > 40.0) {
            throw new IllegalArgumentException();
        }
        double total = Math.round((classwork + exam) * 10.0) / 10.0;
        return total;
    }

    public Grade toGrade(double total) {
        if (total < 0.0 || total > 100.0) {
            throw new IllegalArgumentException();
        }
        if (total >= 80.0) {
            return Grade.A;
        } else if (total >= 70.0) {
            return Grade.B;
        } else if (total >= 60.0) {
            return Grade.C;
        } else if (total >= 50.0) {
            return Grade.D;
        } else {
            return Grade.F;
        }
    }
}