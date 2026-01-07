import java.util.HashMap;

public class AccountStore {
  private HashMap<Integer, Account> accounts = new HashMap<>();

  public void addAccount(Account account) {
    accounts.put(account.getAccountNumber(), account);
  }

  public Account getAccount(int accountNumber) {
    return accounts.get(accountNumber);
  }

  public void removeAccount(int accountNumber) {
    accounts.remove(accountNumber);
  }

  public Account findAccountByOwner(String ownerFullName) {
    for (Account account : accounts.values())
      if (account.ownerFullName.equals(ownerFullName))
        return account;

    return null;
  }
}
