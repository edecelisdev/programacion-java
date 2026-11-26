package ud05.ejercicios_iniciales;

public class Account {
    private String id;
    private String name;
    private int balance;

    public Account(String id, String name) {
        this(id, name, 0);
    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
        balance += amount;
        return balance;
    }

    public boolean debit(int amount) {
        boolean can = true;
        if (balance >= amount)
            balance -= amount;
        else
            can = false;
        return can;
    }

    public boolean transferTo(Account another, int amount) {
        boolean can = true;
        if (balance >= amount) {
            debit(amount);
            another.credit(amount);
        } else
            can = false;
        return can;
    }

    @Override
    public String toString() {
        return "Account [id=" + id + ", name=" + name + ", balance=" + balance + "]";
    }

}
