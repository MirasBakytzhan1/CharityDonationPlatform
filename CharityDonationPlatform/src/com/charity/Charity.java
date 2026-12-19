package com.charity;

import java.util.ArrayList;

public class Charity {
    private int id;
    private String name;
    private String description;
    private ArrayList<Donation> donations;

    public Charity(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.donations = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ArrayList<Donation> getDonations() {
        return new ArrayList<>(donations);
    }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    public void receiveDonation(Donation donation) {
        if (donation != null && !donations.contains(donation)) {
            donations.add(donation);
        }
    }

    public double getTotalDonations() {
        double total = 0;
        for (Donation donation : donations) {
            total += donation.getAmount();
        }
        return total;
    }

    public void displayInfo() {
        System.out.println("Charity ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Number of donations: " + donations.size());
        System.out.printf("Total received: %.2f KZT%n", getTotalDonations());
    }
}
