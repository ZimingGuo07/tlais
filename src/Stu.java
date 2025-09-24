public class Stu implements Comparable<Stu>{
    private String name;
    private int age;
    public Stu(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public Stu(String s) {
        this(s.split("-")[0],Integer.parseInt(s.split("-")[1]));
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Stu o) {
        int i=this.age-o.age;
        i=i==0?this.name.compareTo(o.name):i;
        return i;
    }

    @Override
    public String toString() {
        return "Stu{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
