package Exam.club.model;

public class basicmembership extends membership {
    public basicmembership(String name, int month) {
        super(name, month);
    }

    public basicmembership(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    public double monthlyFee() {
        return 1000.0;
    }
}
