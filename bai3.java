public class bai3 {
    public static void main(String[] args) {
        int candoimau = 1;

        for(int i = 7; i >= 1 ; i--) {
            for (int j = 1; j <= i; j++) {
                if (j == candoimau){
                    System.out.print("\u001B[34m" + "*" + "\u001B[0m");
                }else{
                    System.out.print("*");
                }

            }System.out.println();
        }

    }
}
