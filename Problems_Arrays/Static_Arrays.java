
import java.util.Arrays;

class Main {
    public static void main(String[] args) {
        int[] arr = {3, 2, 2, 1, 0, 1, 2, 3, 9, 10, 11, 12};
        int[] arr2 = {1, 2, 3, 3, 4, 4, 5, 5, 6, 7};
        // int[] result = removeElement(arr, 2);
        //System.out.println(Arrays.toString(removeElement(arr, 2)));
        //System.out.println(Arrays.toString(removeDuplicateSorted(arr2)));
        //System.out.println(Arrays.toString(shuffleArray(arr, 4)));
        //System.out.println(Arrays.toString(shuffleArrayAnySet(arr, 3)));
    }

    public  static int[] removeElement(int[] arr, int val) {
        int left = 0;
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] != val) {
                arr[left] = arr[right];
                left++;
            }
        }
            return Arrays.copyOfRange(arr, 0, left);
    }

    public static int[] removeDuplicateSorted(int[] arr) {
        int left = 0;
        for (int right = 0; right < arr.length - 1; right++) {

            if  (arr[right + 1] != arr[right]) {
                left++;
                arr[left] = arr[right + 1];
            }
        }
        return Arrays.copyOfRange(arr, 0, left + 1);
    }

    public static int[] shuffleArray(int[] arr, int n) {

        int[] r = new int[arr.length];
        for (int i = 0; i < n; i++) {
            r[2 * i] = arr[i];
            r[2 * i + 1] = arr[n + i];
        }

        return r;
    }

     public static int[] shuffleArrayAnySet(int[] arr, int n) {

        int[] r = new int[arr.length];
         int groupSize = arr.length / n;
        for (int i = 0; i < arr.length; i++) {
            int groupOffset =  (i % n) * groupSize;
            int itemOffset = i / n;
            r[i] = arr[groupOffset + itemOffset];
        }

        return r;
    }
}
