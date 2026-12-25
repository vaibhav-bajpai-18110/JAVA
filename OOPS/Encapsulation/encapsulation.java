class BankAccount{
    private double balance;

    public void deposit(double amount){
        if(amount>0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount <= balance){
            balance -= amount;
        }
    }

    public double getAmount(){
        return balance;
    }
}

class Main{
    public static void main(String[] args){

        BankAccount amount = new BankAccount();
        amount.deposit(5000);
        amount.withdraw(1000);
        System.out.println(amount.getAmount());
    }
}