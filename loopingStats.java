public class loopingStats {
    public static void main(String[] args) {
        int n=5;
        int sum=0;
        for (int i=1; i<=n; i++){
            sum *=i;
        }
        System.out.println("Sumof first "+n+" natural numbers is: "+sum);
    }
    }