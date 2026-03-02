import java.util.*;

abstract class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = bal;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public double getBalance() { return balance; }
    public void setBalance(double bal) { balance = bal; }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit Successful ✅");
    }

    public abstract void withdraw(double amount);

    public void displayDetails() {
        System.out.println("Acc No: " + accountNumber +
                " | Name: " + accountHolderName +
                " | Balance: ₹" + balance);
    }
}
class SavingsAccount extends BankAccount {
    public SavingsAccount(int accNo, String name, double bal) {
        super(accNo, name, bal);
    }
    public void withdraw(double amount) {
        if (getBalance() - amount >= 1000) {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw Successful ✅");
        } else {
            System.out.println("Minimum balance ₹1000 required ❌");
        }
    }
}
class CurrentAccount extends BankAccount {
    public CurrentAccount(int accNo, String name, double bal) {
        super(accNo, name, bal);
    }
    public void withdraw(double amount) {
        if (getBalance() + 5000 >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw Successful ✅");
        } else {
            System.out.println("Overdraft limit exceeded ❌");
        }
    }
}
class BankService {
    ArrayList<BankAccount> list = new ArrayList<>();
    int accNo = 1001;

    public void createAccount(String name, double bal, int type) {
        BankAccount acc;
        if (type == 1)
            acc = new SavingsAccount(accNo++, name, bal);
        else
            acc = new CurrentAccount(accNo++, name, bal);
        list.add(acc);
        System.out.println("Account Created. Acc No: " + acc.getAccountNumber());
    }

    public BankAccount find(int no) {
        for (BankAccount acc : list)
            if (acc.getAccountNumber() == no)
                return acc;
        return null;
    }

    public void deposit(int no, double amt) {
        BankAccount acc = find(no);
        if (acc != null) acc.deposit(amt);
        else System.out.println("Account not found ❌");
    }

    public void withdraw(int no, double amt) {
        BankAccount acc = find(no);
        if (acc != null) acc.withdraw(amt);
        else System.out.println("Account not found ❌");
    }

    public void transfer(int from, int to, double amt) {
        BankAccount a = find(from);
        BankAccount b = find(to);
        if (a != null && b != null && a.getBalance() >= amt) {
            a.setBalance(a.getBalance() - amt);
            b.setBalance(b.getBalance() + amt);
            System.out.println("Transfer Successful ✅");
        } else System.out.println("Transfer Failed ❌");
    }

    public void displayAll() {
        for (BankAccount acc : list)
            acc.displayDetails();
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();
        int choice;
        do {
            System.out.println("\n===== Welcome to Web Plus Bank =====");
            System.out.println("1.Create Account 2.Deposit 3.Withdraw 4.Transfer 5.View All 6.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("1.Savings 2.Current: ");
                    int type = sc.nextInt();
                    bank.createAccount(name, bal, type);
                    break;

                case 2:
                    System.out.print("Enter Acc No: ");
                    bank.deposit(sc.nextInt(), sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter Acc No & Amount: ");
                    bank.withdraw(sc.nextInt(), sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter From Acc, To Acc & Amount: ");
                    bank.transfer(sc.nextInt(), sc.nextInt(), sc.nextDouble());
                    break;

                case 5:
                    bank.displayAll();
                    break;

                case 6:
                    System.out.println("Thank you 👋");
                    break;

                default:
                    System.out.println("Invalid choice ❌");
            }
        } while (choice != 6);
        sc.close();
    }
}