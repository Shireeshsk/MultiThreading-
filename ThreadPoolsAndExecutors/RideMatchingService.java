package ThreadPoolsAndExecutors;

public class RideMatchingService {
    public void requestRide(String riderId){
        Thread matchThread = new Thread(()->{
            System.out.println("Matching rider : "+riderId+" to a driver...");
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
            System.out.println("Ride matched for rider "+riderId);
        });
        matchThread.start();
    }
}

class Main{
    public static void main(String args[]){
        RideMatchingService rs1 = new RideMatchingService();
        RideMatchingService rs2 = new RideMatchingService();
        rs1.requestRide("sk1");
        System.out.println("Task1 running...");
        rs2.requestRide("sk2");
        System.out.println("Task2 running...");
    }
}
