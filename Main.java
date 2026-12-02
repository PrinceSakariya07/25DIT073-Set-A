package Exam.club.app;

import Exam.club.model.basicmembership;
import Exam.club.model.freezable;
import Exam.club.model.freezeLimitException;
import Exam.club.model.invaliddurationException;
import Exam.club.model.membership;
import Exam.club.model.premiummembership;

public class Main {
    public static void main(String[] args) {
        membership[] memberships = {
            new basicmembership("Asha", 3),
            new basicmembership("Ravi"),
            new premiummembership("Meera", 6),
            new premiummembership("Karan", 12)
        };

        for (int i = 0; i < memberships.length; i++) {
            membership membership = memberships[i];
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new basicmembership("Tina", 0);
        } catch (invaliddurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        processFreeze(memberships[2], 20);
        processFreeze(memberships[2], 15);
        processFreeze(memberships[3], 30);
        processFreeze(memberships[0], 10);

        double total = 0.0;
        for (int i = 0; i < memberships.length; i++) {
            total += memberships[i].totalFee();
        }
        System.out.println("Summary: created=" + membership.getCreated()
                + ", totalFee=Rs. " + String.format("%.2f", total));
    }

    private static void processFreeze(membership membership, int days) {
        if (membership instanceof freezable) {
            freezable freezable = (freezable) membership;
            try {
                freezable.freeze(days);
                System.out.println(membership.getName() + ": frozen " + days + " days");
            } catch (freezeLimitException exception) {
                System.out.println(membership.getName() + ": " + exception.getMessage());
            }
        } else {
            System.out.println(membership.getName()
                    + ": freezing not available for " + membership.type());
        }
    }
}
