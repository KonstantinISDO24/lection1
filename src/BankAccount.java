import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;
public class BankAccount {
   private String name;
    private int balance;
    private LocalDateTime openingDate;
    private boolean isBlock;
    private String accountNumber;

    public BankAccount(String name) {
        this.name = name;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlock = false;
        this.accountNumber = generateAccountNumber();
    }
    protected String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public boolean deposit (int amount) {
        System.out.println("Пополнение средств на сумму " + amount);
        if (amount <= 0 || isBlock) {
            System.out.println("Невозможное пополнение!");
            return false;
        }
        this.balance += amount;
        System.out.println("Пополнение баланса " + this.name + " на " + amount + " рублей");
        System.out.println("Баланс аккаунта " + this.name + ": " + this.balance);
        System.out.println(" ");
        return true;
    }
    public boolean withdraw (int amount) {
        System.out.println("Вывод средств на сумму " + amount);
        if (amount <= 0 || isBlock || amount > this.balance) {
            System.out.println("Невозможное снятие!");
            return false;
        }
        this.balance -= amount;
        System.out.println("Вывод средств " + this.name + " на " + amount + " рублей");
        System.out.println("Баланс аккаунта " + this.name + ": " + this.balance);
        System.out.println(" ");
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        System.out.println("Происходит перевод денег на сумму " + amount + " с аккаунта " + this.name + " на аккаунт " + otherAccount.name);
        if (otherAccount == null || amount <= 0 || isBlock || otherAccount.isBlock || amount > this.balance) {
            System.out.println("Невозможный перевод!");
            return false;
        }
        this.balance -= amount;
        otherAccount.balance += amount;
        System.out.println("Перевод на сумму " + amount + " на аккаунт " + otherAccount.name + " прошёл успешно!");
        System.out.println("Баланс аккаунта " + this.name + ": " + this.balance);
        System.out.println(" ");
        return true;
    }


    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public boolean isBlock() {
        return isBlock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setOpeningDate(LocalDateTime openingDate) {
        this.openingDate = openingDate;
    }

    public void setBlock(boolean block) {
        isBlock = block;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return "Банковский счёт: \n" +
                "Владелец счёта: " + name + "\n" +
                "Баланс: " + balance + "\n" +
                "Дата открытия: " + openingDate + "\n" +
                "Номер счёта: " + accountNumber + "\n" +
                "Статус: " + (isBlock ? "Заблокирован" : "Работает" + "\n");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(accountNumber, that.accountNumber);
    }
    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}
