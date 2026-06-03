/* @author <Rusa Korinteli> */

package homework5;

public class SumEvens {

    public static int sumEvens(int from, int to){
        int sum = 0;

        for (int i = from; i <= to; i++){
            if (i % 2 == 0){
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int age = 25;
        System.out.println("sum of evens: " + sumEvens(1, age
                * 2));

    }

}
