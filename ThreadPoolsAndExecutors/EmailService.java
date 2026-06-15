package ThreadPoolsAndExecutors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EmailService {
    private static final ExecutorService executor = Executors.newFixedThreadPool(10);

    public static void sendEmail(String recipient){
        executor.execute(()->{
            System.out.println("Sending email to "+recipient+" on "+Thread.currentThread().getName());
            try{
                Thread.sleep(2000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            System.out.println("Email sent to : "+recipient);
        });
    }
    public static void shutdown() throws Exception{
        executor.shutdown();
    }
}

class Shireesh {
    public static void main(String args[]) throws Exception{
        for(int i = 0;i<101;i++){
            EmailService.sendEmail("user"+i+"@gmail.com");
        }
        EmailService.shutdown();
    }
}
