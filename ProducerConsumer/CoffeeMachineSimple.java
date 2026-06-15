package ProducerConsumer;

public class CoffeeMachineSimple {
    public static void main(String args[]){
        CoffeeMachine coffeeMachine = new CoffeeMachine();
        Thread producer = new Thread(()->{
            while(true){
                try{
                    coffeeMachine.makeCoffee();
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        });
        Thread consumer = new Thread(()->{
            while(true){
                try{
                    coffeeMachine.drinkCoffee();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        producer.start();
        consumer.start();
    }

}

class CoffeeMachine{
    private boolean isCoffeeReady = false;
    public synchronized void makeCoffee() throws InterruptedException{
        while(isCoffeeReady){
            wait();
        }
        System.out.println("Coffee is beign prepared...");
        Thread.sleep(2000);
        isCoffeeReady = true;
        System.out.println("Coffee is ready...");
        notify();
    }

    public synchronized void drinkCoffee() throws InterruptedException{
        while(!isCoffeeReady){
            wait();
        }
        System.out.println("Consuming coffee...");
        Thread.sleep(2000);
        isCoffeeReady = false;
        System.out.println("Coffee consumed...");
        notify();
    }
}