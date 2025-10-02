//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Кирилл Учаев");
        BankAccount acc2 = new BankAccount("Никита Брянцев");
        BankAccount acc3 = new BankAccount("тест1") {
            @Override
            protected String generateAccountNumber() {
                return acc1.getAccountNumber();
            }
        };

        System.out.println(acc1);
        System.out.println(acc2);

        acc1.deposit(3000);
        acc1.transfer(acc2, 1000);
        System.out.println(acc1);

        acc2.withdraw(3000);
        acc1.transfer(acc2, 5000);

        acc2.setBlock(true);
        System.out.println(acc2);
        System.out.println();
        acc2.deposit(1000);

        acc1.withdraw(1000);

        System.out.println(acc1.getAccountNumber());
        System.out.println(acc3.getAccountNumber());

        System.out.println(acc1.getAccountNumber().equals(acc1.getAccountNumber()));
        System.out.println(acc3.getAccountNumber().equals(acc1.getAccountNumber()));
        System.out.println(acc1.getAccountNumber().equals(acc2.getAccountNumber()));

    }
}