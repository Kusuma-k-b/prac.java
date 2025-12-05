

public class Main {
    public static void main(String[] args) {
        int[] array = {12, 45, 78, 23, 56, 92, 34};
        int max = findMax(array);
        System.out.println("The largest number in the array is: " + max);
    }
    
   
    public static int findMax(int[] arr) {
        return findMaxHelper(arr, 0, arr.length - 1);
    }
    
    
    private static int findMaxHelper(int[] arr, int start, int end) {
        if (start == end) {
            return arr[start];
        } else {
            int mid = (start + end) / 2;
            int leftMax = findMaxHelper(arr, start, mid); 
            int rightMax = findMaxHelper(arr, mid + 1, end);
            return Math.max(leftMax, rightMax); 
        }
    }
}




