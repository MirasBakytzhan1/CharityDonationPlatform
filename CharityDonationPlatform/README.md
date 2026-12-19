# Charity Donation Platform

A beginner Java 21 console project for the OOP Assignment 1.

## Subject area
22 — Charity Donation Platform

## Classes
- `Donation` — stores donation details and references its donor and charity.
- `Donor` — stores donor details and tracks the donor's donations.
- `Charity` — stores charity details and tracks received donations.
- `Main` — creates objects, connects them, prints information, and compares donors and donations.

## OOP requirements demonstrated
- Classes, attributes, and constructors
- Methods
- Getters and setters
- Creating multiple object instances in `main`
- Console output
- Comparing multiple objects using their donation totals and amounts
- Encapsulation through private attributes

## Run
Requires JDK 21 or a compatible newer JDK.

From the project root:

```bash
javac -d out src/com/charity/*.java
java -cp out com.charity.Main
```

In VS Code, open the `CharityDonationPlatform` folder and run `Main.java`.

## Note
This is an educational console demonstration. It does not process real payments or store data permanently.
