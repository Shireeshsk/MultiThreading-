package ThreadSafetyAndSynchronization;

public class RaceConditionDemo {
    public static void main(String args[]) throws Exception{
        Runnable r = ()->{
            for(int i = 1;i<101;i++){
                PurchaseCounter.increment();
            }
        };
        Runnable r2 = ()->{
            for(int i = 1;i<101;i++){
                PurchaseCounter.decrement();
            }
        };
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final Answer : "+PurchaseCounter    .getCounter());
    }
}

class PurchaseCounter{
    private static int counter = 0;
    public static void increment(){
        counter++;
    }
    public static void decrement(){
        counter--;
    }
    public static int getCounter(){ return counter;}
}

class PurchaseCounterSyncMethod{
    private static int counter = 0;
    public static synchronized void increment(){
        counter++;
    }
    public static synchronized void decrement(){
        counter--;
    }
    public static int getCounter(){ return counter;}
}

class PurchaseCounterSyncBlock{
    private static int counter = 0;
    public static void increment(){
        synchronized (PurchaseCounterSyncBlock.class){
            counter++;
        }
    }
    public static int getCounter(){ return counter;}
}