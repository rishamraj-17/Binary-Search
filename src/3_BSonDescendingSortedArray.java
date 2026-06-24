public class 3_BSonDescendingSortedArray{
    public static void main(String[] args){
        int[] arr = {1,2,32,4,5,6,7,8,9,12};
    }
    static binarySearchDescending(int[] array, int element){
        int low=0, high=array.length-1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == element) return mid;
            else if (array[mid] < element) high = mid - 1;
            else low = mid + 1;
        }
        return -1;
    }
}