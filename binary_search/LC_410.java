package binary_search;

public class LC_410 {
    public static void main(String[] args) {
        int arr[] = { 3, 6, 2, 8, 4 };
        int res = BS(arr, 2);
        System.out.println(res);
    }

    static int BS(int arr[], int m) {
       int start=maximum(arr);
       int end=sum(arr);
       while (start<=end){
        int mid=start+(end-start)/2;
        if (is_possible(arr,mid,m)){
            end=mid-1;
        }
        else{
            start=mid+1;
        }


       }
    }

    static boolean(int arr[],int mid,int m){
        int current_sum=0;
        for(int i:arr){
            if (current_sum+i>=mid){
                
            }

        }
    }

    static int maximum(int arr[]) {
        int max = arr[0];
        for (int i : arr) {
            if (max < i) {
                max = i;
            } else
                continue;

        }
        return max;
    }

    static int sum(int arr[]) {
        int sum_ = 0;
        for (int i : arr) {
            sum_ += i;
        }

        return sum_;
    }

}
