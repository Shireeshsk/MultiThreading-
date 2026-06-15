package LocksAndSynchronizationMechanism;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ReentarantExample {
}

class TicketBooking{
    private int availableSeats = 1;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicker(String user){
        System.out.println(user + " is trying to book...");
        lock.lock();
        try{
            System.out.println(user + " acquired lock...");
            if(availableSeats>0){
                System.out.println(user + " successfully booked the ticket...");
                availableSeats--;
            }
            else{
                System.out.println(user+" could not book the ticket , No seat left...");
            }
        }finally{
            System.out.println(user + " is releasing the lock...");
            lock.unlock();
        }
    }
}

class ExpringReentarantLock{
    private final ReentrantLock lock = new ReentrantLock();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private volatile boolean isLocked = false;

    public boolean tryLockWithExpiry(long timeoutMillis){
        boolean acquired = lock.tryLock();
        if(acquired){
            isLocked=true;
            scheduler.schedule(()->{
                if(lock.isHeldByCurrentThread() || isLocked){
                    System.out.println("Auto releasing lock after timeout...");
                    unlockSafely();
                }
            },timeoutMillis, TimeUnit.MILLISECONDS);
        }
        return acquired;
    }

    public void unlockSafely(){
        if(lock.isHeldByCurrentThread() || isLocked){
            isLocked = false;
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
                System.out.println(" lock released...");
            }
        }
    }

    public boolean isLocked(){
        return lock.isLocked();
    }
}

class TicketBookingTryLock{
    private int availableSeats = 1;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String user){
        System.out.println(user + " is trying to book...");
        boolean lockAcquired = false;
        try{
            lockAcquired = lock.tryLock(2,TimeUnit.SECONDS);
            if(lockAcquired){
                System.out.println(user +" acquired lock...");
                if(availableSeats>0){
                    System.out.println(user + " successfully booked the ticket...");
                    availableSeats--;
                }
                else{
                    System.out.println(user+" could not book the ticket , No seat left...");
                }
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }finally{
            if(lockAcquired){
                System.out.println(user + " is releasing the lock...");
                lock.unlock();
            }
        }
    }
}