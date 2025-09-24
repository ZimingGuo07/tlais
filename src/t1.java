import java.util.Arrays;

public class t1 {

    String name;
    int age;


    public  t1() {
        this(1,"2");
    }
    public  t1(int age, String name) {
        System.out.println(age);
    }



    public void m1() {
        int age = 10;
        System.out.println(age);
        System.out.println(this.age);

    }
    public void m2() {
        Integer[] bd=new Integer[]{1,2};
        Arrays.sort(bd,this::tes);
    }
    public  int tes(int o1,int o2){
        return o2-o1;
    }





}
