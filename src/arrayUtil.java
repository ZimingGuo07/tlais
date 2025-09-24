import java.util.StringJoiner;

public class arrayUtil {
    public int a=10;
    private arrayUtil(){

    }
    public static void printArray(int[] array){
        StringJoiner sj=new StringJoiner(",","[","]");
        for(int i:array){
            sj.add(String.valueOf(i));
        }
        System.out.println(sj);
    }
}
