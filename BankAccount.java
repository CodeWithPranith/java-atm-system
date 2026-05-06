public class BankAccount {
    double balance;
    private int pin;



    BankAccount(double balance, int pin){
        this.balance = balance;
        this.pin = pin;
    }

    boolean depositAmount(double amount){
        if(amount <=0 ){
            return false;
        }
        balance +=amount;
        return true;
    }
    boolean withdrawAmount(double amount){
        if(amount > balance || amount <= 0){
            return false;
        }
        balance -= amount;
        return true;
    }

    boolean verifyPin(int enteredPin){
        return enteredPin == pin;
    }

    double getBalance(){
        return balance;
    }
}
