/* @author <Rusa Korinteli> */

package homework5;

public class Fibonacci {

    public static long fib(int n){
        if (n == 0){
            return 0;
        }
        if (n == 1){
            return 1;
        }

        long first = 0;
        long second = 1;
        long next = 0;

        for (int i = 2; i <= n; i++){
            next = first + second;
            first = second;
            second = next;
        }
        return next;

    }
    public static void main(String[] args) {
        int age = 25;
        System.out.println("Fibonacci:" + fib(age));
    }
}
