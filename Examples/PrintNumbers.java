package Examples;

public class PrintNumbers {
    public static void main(String args[]){
        NumberPrinting numberPrinting = new NumberPrinting();
        Thread t1 = new Thread(()->numberPrinting.printFirst());
        Thread t2 = new Thread(()->{
            try{
                numberPrinting.printLast();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t2.start();
        t1.start();
    }
}
class NumberPrinting {
    boolean flag = false;
    int num = 1;
    public synchronized void printFirst(){
        while(num<=50){
            System.out.println(num);
            num++;
        }
        notifyAll();
    }
    public synchronized void printLast() throws InterruptedException{
        while(num<=50) wait();
        while(num<=100){
            System.out.println(num);
            num++;
        }
    }
}
