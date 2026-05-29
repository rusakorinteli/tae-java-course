/* @author <Rusa Korinteli> */

package homework4;

public class Calculator {
    public static void main(String[] args) {
        double a = 10;
        double b = 0;
        char op = '/';

        switch (op){
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                System.out.println("ნულზე გაყოფა აკრძალულია");
                break;
            default:
                System.out.println("უცნობი ოპერატორი");
        }

    }
}
