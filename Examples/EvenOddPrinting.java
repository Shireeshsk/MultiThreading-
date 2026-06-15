package Examples;

public class EvenOddPrinting {
    public static void main(String args[]) throws InterruptedException{
        EvenOdd evenOdd = new EvenOdd();
        Thread even = new Thread(()->{
                try{
                    evenOdd.even();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
        },"even-Thread");
        Thread odd = new Thread(()->{
                try{
                    evenOdd.odd();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

        },"odd-Thread");
        even.start();
        odd.start();
        even.join();
        odd.join();
    }
}

class EvenOdd{
    int max=101;
    int num = 1;
    public synchronized void even() throws InterruptedException{
        while(num<max) {
            while (num % 2 != 0 && num<max) wait();
            System.out.println(Thread.currentThread().getName() + " " + num);
            num++;
            notifyAll();
        }
    }
    public synchronized void odd() throws InterruptedException{
        while(num<max) {
            while (num % 2 == 0 && num<max) wait();
            if(num>=max) return;
            System.out.println(Thread.currentThread().getName() + " " + num);
            num++;
            notifyAll();
        }
    }
}
