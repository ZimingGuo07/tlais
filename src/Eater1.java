public class Eater1 extends Thread{
    @Override
    public void run(){
        while(true){
            synchronized (Desk.lock1){
                if(Desk.NUM==0){
                    break;
                }else{
                    if(Desk.G==0){
                        try {
                            Desk.lock1.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else{
                        Desk.NUM--;
                        System.out.println("吃了一碗,还能吃"+Desk.NUM);
                        Desk.G=0;
                        Desk.lock1.notifyAll();
                    }
                }
            }
        }
    }
}
