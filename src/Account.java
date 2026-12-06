public class Account {
    private String id;
    private String name;
    private int balance = 0;

    public Account() {
    }

    public Account(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int credit(int amount) {
        if (amount > 0) {
            this.balance += amount;
        } else
            System.out.println("this transaction is reject the amount should be large then zero");
        return balance;
    }

    public int debit(int amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
        } else
            System.out.println("this transaction is reject the amount should be equal or less then balance");
        return this.balance;

    }

    public int transferTo(Account another, int amount) {
        if (another != null && this != another && amount > 0 && amount <= this.balance) {
            this.debit(amount);
            another.credit(amount);
            System.out.println("transaction done by: " + amount + " success from: " + this.name + " to: " + another.getName());
        } else {
            System.out.println("error there some issue");
        }
        return this.balance;
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", name=" + name + ", balance=" + balance + "}";
    }
}