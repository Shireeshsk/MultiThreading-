package ThreadPoolsAndExecutors;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolExample {
    public static void main(String args[]){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
        Runnable task = () -> System.out.println("Cleaning up expired sessions");
        scheduledExecutorService.scheduleAtFixedRate(task,0,5, TimeUnit.SECONDS);
    }
}
