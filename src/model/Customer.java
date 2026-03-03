package model;

public class Customer extends User {

    private double walletBalance;

    public Customer(int userId, String name, String email, String password, String role, double walletBalance) {
        super(userId, name, email, password, role);
        this.walletBalance = walletBalance;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void addBalance(double amount) {
        walletBalance += amount;
    }

    public void deductBalance(double amount) {
        walletBalance -= amount;
    }
}