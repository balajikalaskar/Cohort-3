public class NegNuO {
 
    
    public static int subarr (int num []){
       
        int start = 0; 
        int end = num.length-1;

       for (int i = 0; i<num.length; i++){
        if (num[i]<0){
            int temp = num [start];
            num [start] = num [i];
            num [i] = temp;
            start ++;

        }
       }


        return 0;
    }

    public static void main(String[] args) {
        
        int num [] = { 1, 2, -3, 4, -5, 6};
        subarr(num);
        for (int i = 0; i<num.length; i++){
            System.out.print(num [i] + " ");
        }

    }




}
