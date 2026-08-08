public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {1,5,10,15,19,44,58,60,71,79,80};
        int target = 79;
        int answer = binarySearch(arr, target);
        System.out.println(answer);
    }

    static int  binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length -1 ;

        while(start <= end){
            int mid = start + (end - start)/2;
            if(target == arr[mid]){
                return mid;
            }else if(target <= arr[mid]){
                end = mid - 1;
            }else if(target >= arr[mid]){
                start = mid +1;
            }
        }
        return -1;
    }
}
