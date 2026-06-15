package DeadLock;

import java.util.Arrays;

public class LockOrderingSimple {
    static class Resource{
        int id;
        int value;

        public Resource(int id, int value) {
            this.id = id;
            this.value = value;
        }
    }

    public static void main(String args[]){
        Resource r1 = new Resource(101,500);
        Resource r2 = new Resource(102,300);
        Runnable task1 = ()->Transfer(r1,r2,30);
        Runnable task2 = ()->Transfer(r2,r1,50);
        new Thread(task1,"t1").start();
        new Thread(task2,"t2").start();
    }
    public static void Transfer(Resource a ,Resource b,int amount){
        Resource[] lock = new Resource[]{a,b};
        Arrays.sort(lock,(x,y)->Integer.compare(x.id,y.id));
        synchronized (lock[0]){
            System.out.println(Thread.currentThread().getName()+" locked "+lock[1].id);
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (lock[1]){
                System.out.println(Thread.currentThread().getName()+" locked "+lock[1].id);
                System.out.println("Transfered "+amount+" from "+a.id+" to "+b.id);
            }
        }
    }
}
