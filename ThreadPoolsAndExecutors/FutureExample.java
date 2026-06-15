package ThreadPoolsAndExecutors;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {
    public static void main(String args[]) throws Exception{
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        Future<Integer> task = executorService.submit(()->{
            Thread.sleep(2000);
            return 42;
        });
        System.out.println("Doing other work...");
        Integer result = task.get();
        System.out.println("Result = "+result);
        executorService.shutdown();
    }
}
