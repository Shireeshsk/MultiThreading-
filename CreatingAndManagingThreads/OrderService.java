package CreatingAndManagingThreads;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class OrderService {

}

class SMSThread extends Thread{
    public void run(){
        try{
            Thread.sleep(2000);
            System.out.println("SMS sent using Thread");
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}

class EmailThread extends Thread{
    public void run(){
        try{
            Thread.sleep(3000);
            System.out.println("Email sent using Thread");
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}

class SMSThreadRunnable implements Runnable{
    @Override
    public void run(){
        try{
            Thread.sleep(2000);
            System.out.println("SMS sent using runnable");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

class ETACalculator implements Callable<String>{
    private final String location;
    public ETACalculator(String location){
        this.location = location;
    }
    @Override
    public String call() throws Exception{
        System.out.println("[ "+Thread.currentThread().getName()+" ] calculating ETA to : "+location);
        Thread.sleep(3000);
        return "ETA to "+location+" : 20 minutes";
    }
}

class Main{
    public static void main(String args[]){
        SMSThreadRunnable smsThreadRunnable = new SMSThreadRunnable();
        Thread smsThread = new Thread(smsThreadRunnable);
        ETACalculator etaCalculator = new ETACalculator("hyderabad");
        FutureTask<String> etaThreadRunnable = new FutureTask<>(etaCalculator);
        Thread etaThread = new Thread(etaThreadRunnable);
        EmailThread emailThread = new EmailThread();
        System.out.println("Task Started...");
        smsThread.start();
        System.out.println("Task1 ongoing...");
        emailThread.start();
        System.out.println("Task 2 ongoing...");
        etaThread.start();
        try{
            smsThread.join();
            emailThread.join();
            String eta = etaThreadRunnable.get();
            System.out.println(eta);
            System.out.println("Task done");
        }catch (Exception e){

        }
    }
}

