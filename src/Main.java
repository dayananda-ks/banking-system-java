class BankAccount{
    private String accountHolderName;
    private String accountNumber;
    private String accountType;
    private double balance;
    private int pin;

    BankAccount(String name,String accNumber,String accType, double bal,int pin){
        this.accountHolderName = name;
        this.accountNumber = accNumber;
        this.accountType = accType;
        this.balance = bal;
        this.pin = pin;
    }
    public int setpin(){
        return pin;
    }
    public void setpin(int pin){
        this.pin = pin;
    }
    public double setterBal(){
        return balance;
    }
    public void getterBal(double balance){
        this.balance = balance;
    }
    public void checkbalance(){
        System.out.println("Balance Amount : " + balance);
    }
    public void deposit(int money){
        if(money > 0){
            balance = balance + money;
            System.out.println("Deposit Amount :" + money);
        }else{
            System.out.println("InSufficient money");
        }
    }
    public void epin(int userpin){
        if(pin == userpin){
            System.out.print("Correct pin");
        }else{
            System.out.print("wrong password");
        }
    }

    public void withdraw(int money){
        if(money > 0 && (balance - money) >= 1000){
            System.out.println("Withdraw Amount : " + (balance - money));
        }else{
            System.out.println("InSufficient money");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount bk = new BankAccount("daya","123","savings account",1000,123);
        bk.setpin(123);
        bk.getterBal(1000);
        bk.deposit(2000);
        bk.withdraw(1000);
        bk.checkbalance();
        bk.epin(124);
    }
}
