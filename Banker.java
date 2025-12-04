class Bank {
    static String bankName = "ABC Bank";
    static String bankAddress = "123 Main St, Cityville";
    static String bankContact = "+1-800-123-4567";

    private Bank() {
        // private constructor to prevent instantiation
    }
}


class User {
    public String accountNo;
    public String name;
    private double wallet;

    public User() {
        String accountNo = "0000";
        String name = "Default User";
        double wallet = 0.0;
    }

    public User(String accountNo, String name, double wallet) {
        this.accountNo = accountNo;
        this.name = name;
        this.wallet = wallet;
    }

    public double getWallet() {
        return this.wallet;
    }

    public void setWallet(double wallet) {
        this.wallet = wallet;
    }

    private void printBankDetails() {
        System.out.println("Bank Name: " + Bank.bankName);
        System.out.println("Bank Address: " + Bank.bankAddress);
        System.out.println("Bank Contact: " + Bank.bankContact);
    }

    private void printUserDetails() {
        System.out.println("Account No: " + this.accountNo);
        System.out.println("Name: " + this.name);
        System.out.println("Wallet Balance: " + this.wallet);
    }

    public void showPassbook() {
        System.out.println("############# User Info #############");
        this.printBankDetails();
        this.printUserDetails();
        System.out.println("#####################################");
    }
}


public class Banker {
    public static void main(String[] args) {
       User user1 = new User("0001","Alice", 1000.0);
       user1.showPassbook();
       // credit 500 to wallet
       double currentBalance = user1.getWallet();
       double newBalance = currentBalance + 500;
       user1.setWallet(newBalance);
       user1.showPassbook();
       // debit 200 from wallet
       currentBalance = user1.getWallet();
       newBalance = currentBalance - 200;
       user1.setWallet(newBalance);
       user1.showPassbook();

       User user2 = new User();
       user2.showPassbook();
    }
}