public class upperBound {
    public static void main(String[] args) {
        // upper bound mein >taregt wali value;
        int arr[] = {10,20,30,30,40,41,90}; // sorted array mein he we can apply only this binary search;
        int start =0;
        int end = arr.length-1;
        int target = 20;
        int idx = -1;

        while (start<=end) {
            int mid = (start+end)/2;
            if(arr[mid]>target){
                idx = mid;
                end = mid-1;
            } else{
                start = mid+1;
            }
        }
        System.out.println(idx);
    }
}
