package Exam.club.model;

public abstract class membership {
    private final String id;
    private final String name;
    private final int months;
    private static int created=0;

    public membership(String name, int month) {
        if (month < 1 || month > 24) {
            throw new invaliddurationException("Invalid duration --> "+"(allowed 1 to 24)");
        }

        created++;
        this.id = String.format("FC%03d", created);
        this.name = name;
        this.months = month;
    }

    public membership(String name) {
        this(name, 1);
    }

    public abstract String type();

    public abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months
                + " month Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return created;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }
}
