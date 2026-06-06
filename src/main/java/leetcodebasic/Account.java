package leetcodebasic;

abstract class Account {
    private double balance;

    public void deposit(double amount) {
        balance += amount;
    }
}
