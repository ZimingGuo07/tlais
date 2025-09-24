public class Cook1 extends Thread{
    @Override
    public void run(){
        while(true){
            synchronized (Desk.lock1){
                if(Desk.NUM==0){
                    break;
                }else{
                    if(Desk.G==1){
                        try {
                            Desk.lock1.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }else{
                        System.out.println("厨师做了一份饭");
                        Desk.G=1;
                        Desk.lock1.notifyAll();
                    }
                }
            }
        }
    }
}
