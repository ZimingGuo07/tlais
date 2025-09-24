import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Threaddemo extends Thread{
    static int NUM=100;
    static Lock lock1=new ReentrantLock();
    @Override
    public void run() {
        while(true){
            lock1.lock();
            try{if(NUM>0){
                NUM--;
                System.out.println(getName()+"卖出1张票还有"+NUM);
            }else{
                break;}} catch (Exception e) {
                throw new RuntimeException(e);
            }
            finally {
                lock1.unlock();
            }
        }
    }
}
