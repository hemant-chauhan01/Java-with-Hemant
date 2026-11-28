import java.util.*;

class Student{
    private String rollNo;
    private String sName;
    
    public Student(String rollNo , String sName){
        this.rollNo = rollNo;
        this.sName = sName;
    }
    public String getrollNo(){
        return rollNo;
    }
    public String getsName(){
        return sName;
    }
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Student s1 = (Student) o;
        return rollNo.equals(s1.rollNo);
    }
    @Override
    public int hashCode(){
        return rollNo.hashCode();
    }
}
class WorkShop extends Student{
    private String trackName;

    public WorkShop(String rollNo , String sName , String trackName){
        super(rollNo, sName);
        this.trackName = trackName;
    } 
    public String gettrackName(){
        return trackName;
    }
}
public class StudentN{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HashSet<WorkShop> set = new HashSet<>();
        System.out.print("enter number : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            String no = sc.next();
            String name = sc.next();
            String track = sc.next();
            set.add(new WorkShop(no , name , track));
        }
        String check = sc.next();

        boolean isRegister = set.contains(new WorkShop(check, "", " "));

        System.out.println(set.size());
        System.out.println(isRegister);
        sc.close();
    }

}