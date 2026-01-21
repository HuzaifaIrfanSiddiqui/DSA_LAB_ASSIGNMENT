public class FibonacciRec {

    public static int fib(int n){
        if (n <= 1)
            return n;
        return fib(n-1) + fib(n-2);
    }

    public static void main(String[] args){
        System.out.println("The fibonacci number at position 6: " + fib(6));
    }
}
