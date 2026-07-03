
package vu.accounts;

public class Accounts {

    public static void main(String[] args) {

        Customer customer = new Customer("Mabimba Cool Warrior");

        SavingsAccount savings =
                new SavingsAccount("SAV001", 100000, 5);

        CurrentAccount current =
                new CurrentAccount("CUR001", 50000, 30000);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(20000);

        if (savings.withdraw(50000)) {
            System.out.println("Savings withdrawal successful.");
        } else {
            System.out.println("Savings withdrawal denied.");
        }

        savings.addInterest();

        if (current.withdraw(70000)) {
            System.out.println("Current account withdrawal successful.");
        } else {
            System.out.println("Current account withdrawal denied.");
        }

        System.out.println("\n===== Savings Account =====");
        System.out.println(savings.generateStatement());

        System.out.println("\n===== Current Account =====");
        System.out.println(current.generateStatement());

        System.out.println("\nCustomer Total Worth : UGX "
                + customer.totalWorth());

    }

}