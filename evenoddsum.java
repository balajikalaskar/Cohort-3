import java.util.Scanner;

public class evenoddsum {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter some numbers:");

        int num [] = new int[5];
        for (int i = 0; i<num.length; i++){
            num [i] = sc.nextInt();
        }

        int Evnum = 0;
        int Oddnum = 0;

        for(int i = 0; i<num.length; i++){
            if(num[i]%2==0) {
                Evnum += num[i];
            }else {
                Oddnum += num[i];
            }
        }
        System.out.println("Sum of even numbers that you have entered: " + Evnum);
        System.out.println("Sum of odd numbers that you have entered: " + Oddnum);
        



      
       
 sc.close();
    }
    
}
