/* @author <Rusa Korinteli> */

package homework5;

public class MultiplicationTable {

    public static void printTable(int n){
        for (int i = 1; i <= 10; i++){
            int result = n * i;
            System.out.println(n + " * " + i + " = " + result);
        }
    }
    public static void main(String[] args) {
        int birthMonth = 11;
        System.out.println("Multiplication Table:");
        printTable(birthMonth);
    }

}
