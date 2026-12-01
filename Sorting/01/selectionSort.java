import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args) {
        int arr[] = {6,4,2,1,0};
        for(int i=0; i<arr.length-1; i++){ // <n-1 tak
            int min = arr[i];
            int idx =i;
            for(int j=i+1; j<arr.length; j++){  // min ko nikalte jao and uski position par rakhte jao
                if(arr[j]<min){
                    min = arr[j];
                    idx =j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }
}
