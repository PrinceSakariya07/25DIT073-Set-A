package Exam.club.model;

public interface freezable {
    int MAX_FREEZE_DAYS = 30;

    void freeze(int days) throws freezeLimitException;

    int getFrozenDays();
}

