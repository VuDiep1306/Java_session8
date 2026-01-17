package exercise04;

public class BankAccount implements IBank {
    private String accountId;
    private double balance;
    private String userName;
    private String phoneNumber;

    public BankAccount(String accountId, String userName, String phoneNumber) {
        this.accountId = accountId;
        this.balance = 0.0;
        this.userName = userName;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Da nhan tien: " + amount);
    }

    @Override
    public void withdraw(double amount) {
    if (amount<= balance) {
        balance -= amount;
        System.out.println("Da chuyen tien: " + amount);
    } else {
        System.out.println("Khong du so du de chuyen tien");
    }
    }
    public void displayBalance() {
        System.out.println("So du tai khoan _(" + accountId + "): " + balance);
    }

    public String getAccountId() {
        return accountId;
    }
}

