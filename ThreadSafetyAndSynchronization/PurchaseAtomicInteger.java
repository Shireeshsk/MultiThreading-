package ThreadSafetyAndSynchronization;

import java.util.concurrent.atomic.AtomicInteger;

public class PurchaseAtomicInteger {
    public static void main(String args[]) throws InterruptedException{
        PurchaseAtomicCounter purchaseAtomicCounter = new PurchaseAtomicCounter();
        Runnable r = ()->{
            for(int i = 0;i<100;i++){
                purchaseAtomicCounter.Increment();
            }
        };
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final Answer : "+purchaseAtomicCounter.getCount());
    }
}

class PurchaseAtomicCounter{
    private AtomicInteger likes = new AtomicInteger(0);
    public void Increment(){
        int prev , next;
        do{
            prev = likes.get();
            next = prev+1;
        }while(!likes.compareAndSet(prev,next));
    }

    public int getCount(){
        return likes.get();
    }
}
