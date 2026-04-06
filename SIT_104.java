import java.util.Arrays;

public class SIT_104 
{
    public static void main(String[] args) 
    {
        int[] arr = {101,102,103,104,105,106};
        int k = 3;

        rotate(arr, k);

        System.out.println(Arrays.toString(arr));
    }
    
    static void rotate(int[] arr, int k) 
    {
        int n = arr.length;
        k %= n;

        reverse(arr, 0, n-1); //step 1: reverse whole array
        reverse(arr, 0, k-1); //step 2: reverse first k elements
        reverse(arr, k, n-1); //step 3: reverse remaining
    }
    
    static void reverse(int[] arr, int start, int end) 
    {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
