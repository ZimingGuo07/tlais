import java.util.concurrent.ArrayBlockingQueue;

public class Eater2 extends Thread{
    public ArrayBlockingQueue<String> queue;
    public Eater2(ArrayBlockingQueue<String> queue){
        this.queue=queue;
    }
    @Override
    public void run() {
        while (true){

                try {
                    String food = queue.take();
                    System.out.println(food);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


        }
    }
}
