package com.charity;

public class Donation {
    private int id;
    private double amount;
    private String date;
    private String purpose;
    private Donor donor;
    private Charity charity;

    public Donation(int id, double amount, String date, String purpose,
                    Donor donor, Charity charity) {
        this.id = id;
        setAmount(amount);
        this.date = date;
        this.purpose = purpose;
        this.donor = donor;
        this.charity = charity;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getPurpose() { return purpose; }
    public Donor getDonor() { return donor; }
    public Charity getCharity() { return charity; }

    public void setId(int id) { this.id = id; }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Donation amount must be positive.");
        }
        this.amount = amount;
    }

    public void setDate(String date) { this.date = date; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public void setDonor(Donor donor) { this.donor = donor; }
    public void setCharity(Charity charity) { this.charity = charity; }

    public void displayInfo() {
        System.out.println("Donation ID: " + id);
        System.out.printf("Amount: %.2f KZT%n", amount);
        System.out.println("Date: " + date);
        System.out.println("Purpose: " + purpose);
        System.out.println("Donor: " + donor.getName());
        System.out.println("Charity: " + charity.getName());
    }
}
