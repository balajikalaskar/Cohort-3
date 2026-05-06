import java.util.*;
public class Arrays {

    // public static int Bisearch (int num [],int key){
       
       

    // }
    public static void main(String[] args) {

        int num [] = {4, 6, 8 , -10 , 23 ,78};
        int sum = 0;
        int maxsum= Integer.MIN_VALUE;
        for (int i = 0; i<num.length; i++){
            int start = i;
            for (int j= i; j < num.length; j++){
                int end = j;
                for (int k = start ; k<= end ; k++){
                    sum += num[k];
                }
                 if (maxsum<sum){
                        maxsum = sum;
                     }
                     System.out.println(maxsum);
            }
            System.out.println();
        }

    }
}