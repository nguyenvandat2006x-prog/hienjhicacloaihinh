public class bai1 {
    public static void main(String[] args) {
        int cot = 7;
        int hang = 5;
        int candoimau = 0;
        for(int i = 0; i < hang;i++) {
            for (int j = 0; j < cot; j++) {
                if(j == candoimau){
                    System.out.print("\u001B[34m"+"*"+"\u001B[0m");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
        }


