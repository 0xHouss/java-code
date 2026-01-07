public class Account {
  private int accountNumber;
  public String ownerFullName;
  private double balance;

  public Account(int accountNumber, String ownerFullName, double initialBalance) {
    this.accountNumber = accountNumber;
    this.ownerFullName = ownerFullName;
    balance = initialBalance;
  }

  public void deposit(double amount) {
    if (amount <= 0)
      throw new IllegalArgumentException("Deposit amount must be positive");

    balance += amount;
  }

  public void withdraw(double amount) {
    if (amount <= 0)
      throw new IllegalArgumentException("Withdrawal amount must be positive");
    if (amount > balance)
      throw new IllegalArgumentException("Insufficient funds");

    balance -= amount;
  }

  public double getBalance() {
    return balance;
  }

  public int getAccountNumber() {
    return accountNumber;
  }
}
