public class bai2 {
    public static void main(String[] args) {
        int candoimau =0;
        double hang = 7;
        for(int i = 0; i <= 7 ; i++){
            for(int j = 0 ; j < i ; j++){
                if( j == candoimau){
                    System.out.print("\u001B[34m" + "*" + "\u001B[0m");
                }else{
                    System.out.print("*");
                }

            }
            System.out.println();
        }
    }
}
