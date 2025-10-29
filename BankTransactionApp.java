// Part C: Transaction Management using Spring and Hibernate

// import org.springframework.transaction.annotation.Transactional;
import javax.persistence.*;

@Entity
@Table(name = "Account")
class Account {
    @Id
    private int accNo;
    private String holderName;
    private double balance;

    public Account() {}
    public Account(int accNo, String holderName, double balance) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccNo() { return accNo; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String toString() {
        return accNo + " | " + holderName + " | Balance: " + balance;
    }
}

// Simulated service layer
class BankService {
    // @Transactional  ← In real Spring setup
    public void transfer(Account from, Account to, double amount) throws Exception {
        if (from.getBalance() < amount)
            throw new Exception("Insufficient funds!");
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }
}

public class BankTransactionApp {
    public static void main(String[] args) {
        System.out.println("Simulating Spring + Hibernate Transaction Management...");

        Account acc1 = new Account(101, "Sujal", 5000);
        Account acc2 = new Account(102, "Riya", 3000);

        BankService service = new BankService();

        try {
            service.transfer(acc1, acc2, 1500);
            System.out.println("Transaction Successful!");
        } catch (Exception e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }

        System.out.println("After Transaction:");
        System.out.println(acc1);
        System.out.println(acc2);
    }
}
