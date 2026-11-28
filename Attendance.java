import java.util.*;

class Learner{
    private String sID;
    private String name;
    
    public Learner(String sID , String name){
        this.sID = sID;
        this.name = name;
    }
    public String getId(){
        return sID;
    }
    public String getName(){
        return name;
    }
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Learner ll = (Learner) o;
        return sID.equals(ll.sID);
    }
    @Override
    public int hashCode(){
        return sID.hashCode();
    }
}
class LabStudent extends Learner{
    private int systemN;
    
    public LabStudent(String sID , String name , int systemN){
        super(sID,name);
        this.systemN = systemN;
    }
    public int getsystemN(){
        return systemN;
    }
    public void printAttendance(){
        //System.out.println(getId() + ":" + getName() + "#" + getsystemN());
        System.out.println(getId() + " - " + getName() + " (PC #" + getsystemN() + ")");
    }
}
public class Attendance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        
        LinkedHashSet<LabStudent> lab = new LinkedHashSet<>();
        for(int i = 0; i < n ; i++){
            String id = sc.next();
            String nm = sc.next();
            int ss = sc.nextInt();
            lab.add(new LabStudent(id, nm , ss));
        }
        Iterator<LabStudent> it1 = lab.iterator();
        while(it1.hasNext()){
            LabStudent at = it1.next();
            at.printAttendance();
        }
        sc.close();
        
    }
}
















