package Exam.club.model;

public class premiummembership extends membership implements freezable {
    private int frozendays;

    public premiummembership(String name, int month) {
        super(name, month);
    }

    public premiummembership(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    public double monthlyFee() {
        return 2500.0;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total = total - (total * 0.10);
        }
        return total;
    }

    @Override
    public void freeze(int days) throws freezeLimitException {
        int daysLeft = MAX_FREEZE_DAYS - frozendays;
        if (frozendays + days > MAX_FREEZE_DAYS) {
            throw new freezeLimitException("Freeze limit exceeded: only " + daysLeft + " days left");
        }
        frozendays = frozendays + days;
    }

    @Override
    public int getFrozenDays() {
        return frozendays;
    }
}
