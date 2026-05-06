public class ButterflyPattern {
    public static void main(String[] args) {
        int totrow = 4;
       int totcol = 4;
       
       for (int i = 1; i<=4; i++){
        for(int j = 1; j<=i; j++){
            System.out.print("*" );
        }
        for (int j = 1; j<= totcol-i; j++){
            System.out.print(" ");
        }
        for (int j = 1; j<= totcol-i; j++){
            System.out.print(" ");
        }
        for(int j = 1; j<=i; j++){
            System.out.print("*" );
        }
        System.out.println();

       }
        for (int i = 1; i<=4; i++){
        for(int j = 1; j<=totcol-i+1; j++){
            System.out.print("*" );
        }
        for (int j = 1; j<= i-2+1; j++){
            System.out.print(" ");
        }
        for (int j = 1; j<= i-1; j++){
            System.out.print(" ");
        }
        for (int j = 1; j<= totcol-i+1; j++){
            System.out.print("*");
        }
        
        System.out.println();

       }
    }
}
