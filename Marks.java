package project;

public class Marks {

    private double assignment, quiz, mid, fin;

    public Marks(double a, double q, double m, double f) {
        assignment = a;
        quiz = q;
        mid = m;
        fin = f;
    }

    public double totalMarks() {
        return assignment + quiz + mid + fin;
    }
}
