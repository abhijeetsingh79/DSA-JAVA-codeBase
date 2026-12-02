public class binarySearch {
    public static void main(String[] args) {
        int arr[] = {5,6,7,8,9,10};
        int start =0;
        int end = arr.length-1;
        int target =10;

        while(start<=end){
            int mid = (start+end)/2;
            if(target==arr[mid]){
                System.out.println("found at Idx : "+mid);
                break;
            } else if(target>arr[mid]){
                // go right
                start = mid+1;
            } else{
                // go left
                end = mid-1;
            }
        }
        
    }
}
