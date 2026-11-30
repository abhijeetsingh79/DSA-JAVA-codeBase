import java.sql.Array;
import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args) {
        int arr[] = {4,1,5,2,3};

        for(int i=1; i<arr.length; i++){
            int j;
            int current = arr[i];
            for(j=i-1; j>=0; j--){
                
                if(arr[j]>current){  // arr[j]=prv : arr[i]= current;
                    arr[j+1] = arr[j];
                } else{
                    break;
                }
            }
            arr[j+1] = current;  // j+1 bcz j-- ho gaya na
            
        }
        System.out.println(Arrays.toString(arr));
    }
}
