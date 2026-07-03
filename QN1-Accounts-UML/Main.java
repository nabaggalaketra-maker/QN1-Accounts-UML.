public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Alice");

        SavingsAccount savings = new SavingsAccount("S001", 1000, 5);
        CurrentAccount current = new CurrentAccount("C001", 500, 200);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(200);
        savings.withdraw(300);
        savings.addInterest();

        current.withdraw(600);

        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: " + customer.totalWorth());
    }
}
