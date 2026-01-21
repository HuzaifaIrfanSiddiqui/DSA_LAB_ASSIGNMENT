public class RecursiveFactorial {

    public static int fact(int n){
        if (n == 1)
            return n;

        return n * fact(n-1);
    }

    public static void main(String[] args){
        System.out.println("The factorial of 5 is: " + fact(5));
    }
}
