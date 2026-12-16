package evfleet.model.transaction;

public class Customer{
    private String customerId;
    private String name;
    private boolean isMember;
    private double walletBalance;

    public Customer(String customerId, String name, boolean isMember, double walletBalance) {
        this.customerId = customerId;
        this.name = name;
        this.isMember = isMember;
        this.walletBalance = walletBalance;
    }

    public boolean deductBalance(double amount) {
        return (walletBalance >= amount) ? (walletBalance -= amount) >= 0 : false;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public boolean isMember() { return isMember; }
    public double getWalletBalance() { return walletBalance; }
        
}