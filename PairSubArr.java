public class PairSubArr {
    
    public static int subarr (int num []){
        for (int i = 0; i<num.length; i++){
            int start = i;
            for (int j = i ; j<num.length; j++){
                int end = j;
                for (int k = start; k<=end; k++){
                    
                    System.out.print(num[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        return 0;
    }

    public static void main(String[] args) {
        
        int num [] = { 1, 2, -3, 4, -5, 6};
        subarr(num);

    }

}
