package com.charity;

import java.util.ArrayList;

public class Donor {
    private int id;
    private String name;
    private String email;
    private ArrayList<Donation> donations;

    public Donor(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.donations = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public ArrayList<Donation> getDonations() {
        return new ArrayList<>(donations);
    }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    public void addDonation(Donation donation) {
        if (donation != null && !donations.contains(donation)) {
            donations.add(donation);
        }
    }

    public double getTotalDonated() {
        double total = 0;
        for (Donation donation : donations) {
            total += donation.getAmount();
        }
        return total;
    }

    public void displayInfo() {
        System.out.println("Donor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.printf("Total donated: %.2f KZT%n", getTotalDonated());
        System.out.println("Number of donations: " + donations.size());
    }
}
