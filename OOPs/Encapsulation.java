package OOPs;
    class BankAccount{
        private double balance;
        public void deposit(double amount){
            if(amount > 0){
                balance += amount;
            }
        }
        public void withdraw(double amount){
            if(balance > 0 && amount <= balance){
                balance -= amount;
            }else{
                System.out.println("Invalid withdraw");
            }
        }
        public double getBalance(){
            return balance;
        }
    }
    class Encapsulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(10000);
        account.withdraw(3000);
        System.out.println(account.getBalance());
        account.withdraw(15000);
        System.out.println(account.getBalance());
    }
}
