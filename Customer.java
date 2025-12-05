interface ATM {
    String withdraw(double amount);
    String deposit(double amount);
    double checkBalance();
}

interface AimOfSbiATM extends ATM {
    String transfer(String fromAcc, String toAcc);
}

interface AimOfCanaraATM extends ATM {
    String printPassbook(String Acc);    
}

class SbiBank {
    double amount = 0.0;
}

class SbiATM extends SbiBank implements AimOfSbiATM  {
    
    @Override
    public String withdraw(double withdrawAmount) {
        double updatedAmount = this.amount - withdrawAmount;
        this.amount = updatedAmount;
        return "Amount debited successfully";
    }

    @Override
    public String deposit(double depositAmount) {
        double updatedAmount = this.amount + depositAmount;
        this.amount = updatedAmount;
        return "Amount credited successfully";
    }

    @Override
    public double checkBalance() {
        return this.amount;
    }

    @Override
    public String transfer(String fromAcc, String toAcc) {
       return "Fund transfered from :" + fromAcc + " to :" + toAcc;
    }

}

class CanaraBank {
     double amount = 0.0;
}
class CanaraATM  extends CanaraBank implements AimOfCanaraATM {

    @Override
    public String withdraw(double withdrawAmount) {
        double updatedAmount = this.amount - withdrawAmount;
        this.amount = updatedAmount;
        return "Amount RS."+withdrawAmount+" debited successfully";
    }

    @Override
    public String deposit(double depositAmount) {
        double updatedAmount = this.amount + depositAmount;
        this.amount = updatedAmount;
        return "Amount RS."+depositAmount+" credited successfully";
    }

    @Override
    public double checkBalance() {
        return this.amount;
    }

    @Override
    public String printPassbook(String Acc) {
        return "Passbook printed successfully";
    }

}

public class Customer {
    public static void main(String[] args) {
        ATM sbiATM = new SbiATM();
        System.out.println(sbiATM.deposit(1500));
        System.out.println(sbiATM.withdraw(200));
        System.out.println("Your current balance is :" + sbiATM.checkBalance());


        ATM canaraATM = new CanaraATM();
        System.out.println(canaraATM.deposit(5000));
        System.out.println(canaraATM.withdraw(2300));
        System.out.println("Your current balance is :" + canaraATM.checkBalance());

    }
}