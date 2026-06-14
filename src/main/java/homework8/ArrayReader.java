/* @author <Rusa Korinteli> */

package homework8;

public class ArrayReader {
    public static int readSafe(int[] arr, int index){
        try {
            return arr[index];
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ინდექსი არასწორი: " + index);
            return -1;
        }
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30};

        int result1 = readSafe(nums, 1);
        System.out.println("readSafe(nums, 1) = " + result1);

        int result2 = readSafe(nums, 10);
        System.out.println("readSafe(nums, 10) = " + result2);
    }
}
