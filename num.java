import java.util.*;
public class num{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random re = new Random();
        int guess = re.nextInt(30);
        int count=0;
    
       while(true){
        System.out.println("Enter a number from 1 to 30");
        int num = sc.nextInt();
        count++;
        if(num== guess){
            System.out.println("Number is found");
            break;
        }
        else if(num<guess){
            System.out.println("Number is greater than the guessed");
        }
        else if(num>guess){
            System.out.println("Number is smaller than the guessed element ");
        }
        // else{
        //     System.out.println("Invalid ");
        // }
       
        

       }
    System.out.println("No of attempt taken" +count);

    }
}
