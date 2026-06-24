public class 2_BS{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(binarySearch(arr,4));
    }
    static int binarySearch(int[] arr, int element){
        int low=0, high=arr.length-1;
        while(low <= high){
            int mid= low + (high-low)/2;
            if(arr[mid] == element) return mid;
            else if(arr[mid] < element) low=mid+1;
            else high=mid-1;
        }
        return -1;
    }
}