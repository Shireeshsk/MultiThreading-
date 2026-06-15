package DeadLock;

public class DeadLockExample {
    public static void main(String args[]) throws Exception{
        BankAccount accountA = new BankAccount("Account-A",1000);
        BankAccount accountB = new BankAccount("Account-B",1000);
        Thread t1 = new Thread(new Transfer(accountA,accountB,100),"t1");
        Thread t2 = new Thread(new Transfer(accountB,accountA,100),"t2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Finished");
    }
}

class BankAccount{
    private final String name;
    private int balance;

    public BankAccount(String name ,int balance){
        this.balance= balance;
        this.name = name;
    }

    public int getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public synchronized void deposite(int amount){
        balance +=amount;
    }

    public synchronized void withdraw(int amount){
        balance -= amount;
    }
}

class Transfer implements Runnable{
    private final BankAccount from;
    private final BankAccount to;
    private final int amount;

    public Transfer(BankAccount from, BankAccount to, int amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public void run(){
        synchronized (from){
            System.out.println(Thread.currentThread().getName()+ " locked "+from.getName());
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (to){
                System.out.println(Thread.currentThread().getName()+" locked "+to.getName());
                from.withdraw(amount);
                to.deposite(amount);
                System.out.println("Transfered "+amount+" from "+from.getName()+" to "+to.getName());
            }
        }
    }
}
