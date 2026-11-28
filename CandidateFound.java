import java.util.*;

class Candidate{
    private String rollNo;
    private String name;
    
    public Candidate(String rollNo, String name){
        this.rollNo = rollNo;
        this.name = name;
        
    }
    public String getrollNo(){
        return rollNo;
    }
    public String getname(){
        return name;
    }
}
class ExamResult extends Candidate{
    private double cgpa;
    
    public ExamResult(String rollNo , String name , double cgpa){
        super(rollNo, name);
        this.cgpa = cgpa;
    }
    public double getcgpa(){
        return cgpa;
    }
    public void printResult(){
        System.out.println(getrollNo() + "|" + getname() + "|" + getcgpa());
    }
}

public class CandidateFound{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        HashMap<String , ExamResult> map = new HashMap<>();
        for(int i = 0 ; i < n; i++){
            String rr = sc.next();
            String nn = sc.next();
            double cc = sc.nextDouble();
            map.put(rr , new ExamResult(rr,nn,cc));
        } 
        String qurey = sc.next();
        if(map.containsKey(qurey)){
            ExamResult res = map.get(qurey);
                res.printResult();
            
        }else{
            System.out.println("Invalid found user");
        }
        sc.close();
    }
}














