package com.charity;

public class Main {
    public static void main(String[] args) {
        Donor donor1 = new Donor(1, "Alex Morgan", "alex@example.com");
        Donor donor2 = new Donor(2, "Daniel Lee", "daniel@example.com");

        Charity charity = new Charity(
                1,
                "Hope Foundation",
                "Supporting education and healthcare projects"
        );

        Donation donation1 = new Donation(
                101, 5000.00, "19.12.2026", "Education support",
                donor1, charity
        );

        Donation donation2 = new Donation(
                102, 10000.00, "19.12.2026", "Healthcare support",
                donor2, charity
        );

        Donation donation3 = new Donation(
                103, 2500.00, "19.12.2026", "School supplies",
                donor1, charity
        );

        donor1.addDonation(donation1);
        donor1.addDonation(donation3);
        donor2.addDonation(donation2);

        charity.receiveDonation(donation1);
        charity.receiveDonation(donation2);
        charity.receiveDonation(donation3);

        System.out.println("===== CHARITY DONATION PLATFORM =====");

        System.out.println("\n--- DONATIONS ---");
        donation1.displayInfo();
        System.out.println();
        donation2.displayInfo();
        System.out.println();
        donation3.displayInfo();

        System.out.println("\n--- DONORS ---");
        donor1.displayInfo();
        System.out.println();
        donor2.displayInfo();

        System.out.println("\n--- CHARITY ---");
        charity.displayInfo();

        System.out.println("\n--- COMPARISON ---");
        if (donor1.getTotalDonated() > donor2.getTotalDonated()) {
            System.out.println(donor1.getName() + " donated more.");
        } else if (donor1.getTotalDonated() < donor2.getTotalDonated()) {
            System.out.println(donor2.getName() + " donated more.");
        } else {
            System.out.println("Both donors donated the same amount.");
        }

        if (donation1.getAmount() > donation2.getAmount()) {
            System.out.println("Donation 101 is larger than Donation 102.");
        } else if (donation1.getAmount() < donation2.getAmount()) {
            System.out.println("Donation 102 is larger than Donation 101.");
        } else {
            System.out.println("The two donations are equal.");
        }

        System.out.printf("Total received by charity: %.2f KZT%n",
                charity.getTotalDonations());
    }
}
