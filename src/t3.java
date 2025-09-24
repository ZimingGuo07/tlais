import java.util.Objects;

public class t3 extends t2 implements Cloneable{
    private int age;
    public int getAge() {
        return age;
    }
    public void c(){
        System.out.println("232");
    }


    @Override
    public t3 clone() {
        try {
            t3 clone = (t3) super.clone();
            // TODO: 复制此处的可变状态，这样此克隆就不能更改初始克隆的内部项
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        t3 t3 = (t3) o;
        return age == t3.age;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(age);
    }

}
