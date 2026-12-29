import java.util.*;

public class StudentMark {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int n = sc.nextInt();

        if( n <= 0){
            System.out.println("No of the student greater than Zero.");
            return;
        }
        int arr[] = new int[n];

        for(int i = 0; i < n ; i++ ){
            arr[i] = sc.nextInt();

        }

        double average_marks = Arrays.stream(arr).average().getAsDouble();
        System.out.println("Average Marks : " + average_marks);

        double max_marks = Arrays.stream(arr).max().getAsInt();
        System.out.println("Maximum number  : " + max_marks);

        Arrays.sort(arr);
        
        for(int i = arr.length - 1 ; i >= 0; i--){
            System.out.print(arr[i] + " ");
        }
        sc.close();


    }
}