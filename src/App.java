public class App {
    public static void main(String[] args) throws Exception {
        runFibonaci();
        runFibonaciRecPD();
        rungetFibonacci();
        
    }

    private static void runFibonaciRecPD() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacciRecPD(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

  

    private static long getFibonacciRecPD(int num, long [] cache) {
        return 0;
    }

    private static void runFibonaci() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacci(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");

    }

    private static long getFibonacci(int i) {
        if (i <= 1) {
            return i;
        }
        return getFibonacci(i - 1) + getFibonacci(i - 2);
    }
    private static long getFibonacciPD(int n, long[] memo){
        if(n<=1){
            return n;
        }
        if(memo[n] !=0){
            return memo;
        }
        memo[n] = getFibonacciPD(n-1, memo);

    }
    public static long fibonacci(int n){
        if (n<=1) 
            return n;
            long[] dp= new long[n+1];
            dp[0]= 0;
            dp[1]=1;
            for(int i = 2; i<=n; i++ ){
                dp[i] = dp[i-1]+dp[i-2];
            }
            return dp[n];
        
    } 
    private static long getFibonacciIter2(int num){
        if(num<=1){
            return num;
            long[] nemo = new long[num+1];
           // memo[0]=0;
            //memo[1]=1;
            for(int i =2;i<=num; i++ ){
                memo[i] = memo[i-1] +  memo[i-2];
            }
            return memo[num];

        }
    }
    
    //nos da on por que guarda el arreglo de los numeros
    //complejidad espacial de o(n) a 0(1)
}
