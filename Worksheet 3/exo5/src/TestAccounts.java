public class TestAccounts {
  public static void main(String[] args) {
    AccountStore store = new AccountStore();

    Account acc1 = new Account(1001, "John Doe", 500.0);
    Account acc2 = new Account(1002, "Test User", 1000.0);

    store.addAccount(acc1);
    store.addAccount(acc2);

    acc1.deposit(200.0);
    acc2.withdraw(150.0);

    System.out.println("Balance of " + acc1.ownerFullName + ": " + acc1.getBalance());
    System.out.println("Balance of " + acc2.ownerFullName + ": " + acc2.getBalance());

    Account foundAccount = store.findAccountByOwner("John Doe");

    if (foundAccount == null)
      return;

    System.out
        .println("Found account for " + foundAccount.ownerFullName + " with balance: " + foundAccount.getBalance());
  }
}
