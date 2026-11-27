import java.util.*;

class UniversityMember{
  private String memberid;
  private String fullName;
  
  public UniversityMember(String memberid,String fullName){
    this.memberid = memberid;
    this.fullName = fullName;
  }
  public String getMemberId(){
    return memberid;
  }
  public String getFullName(){
    return fullName;
  }
  void showProfile(){
    System.out.println(memberid + ":" + fullName);
  }
}
class Professor extends UniversityMember{
  private String Specialization;

  public Professor(String memberid,String fullName,String Specialization){
    super(memberid,fullName);
    this.Specialization = Specialization;
  }
  public String getSpecialization(){
    return Specialization;
  }
  @Override
  public void showProfile(){
    //System.out.println(memberid + ":" + fullName + "| Subject" + Specialization);
    System.out.println(getMemberId() + " : " + getFullName() + " | Subject: " + Specialization);
  }
}
public class UniversityMemberN{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    ArrayList <Professor> record = new ArrayList<>();
    System.out.println("Enter the Number: ");
    int n = sc.nextInt();
    sc.nextLine();
    for(int i = 0; i<n ; i++){
      String id = sc.next();
      String name = sc.next();
      String sp = sc.next();
      record.add(new Professor(id,name,sp));
    }
    for(Professor p : record){
      p.showProfile();
    }
    sc.close();
  }
}