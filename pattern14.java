public class pattern14 {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<=n-1;){
                System.out.println(" ");
            }
            //stars
            for(int j=1;j<=2*i-1;j++){
                System.out.println("*");
            }
            System.out.println();




        }
    }
}
 
