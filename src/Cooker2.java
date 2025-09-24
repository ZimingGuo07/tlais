import java.util.concurrent.ArrayBlockingQueue;

public class Cooker2 extends Thread{
    public ArrayBlockingQueue<String> queue;
    public Cooker2(ArrayBlockingQueue<String> queue){
        this.queue=queue;
    }
    @Override
    public void run() {
        while (true){
                try {
                    queue.put("饭");
                    System.out.println("做好了饭");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
        }
    }
}
