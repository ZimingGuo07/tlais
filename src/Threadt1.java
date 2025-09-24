public class Threadt1 extends Thread{
    private static int NUM=100;
    static  Object obj=new Object();

    @Override
    public void run() {
        while(true){
            synchronized (obj){
                if(NUM<10){
                    System.out.println("stop");
                    break;
                }
                if(NUM>0){NUM--;
                    System.out.println(getName()+"卖出一张票，还有"+NUM+"张票");}
                else{break;}
            }
        }
    }
   }


