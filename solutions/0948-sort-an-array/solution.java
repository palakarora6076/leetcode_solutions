class Solution {
    private void merge(int[] arr, int low, int mid, int high){
        List<Integer> temp=new ArrayList<>();
        int ptr1=low;
        int ptr2=mid+1;
        while (ptr1<=mid && ptr2<=high){
            if (arr[ptr2]>=arr[ptr1]){
                temp.add(arr[ptr1]);
                ptr1++;
            }else{
                temp.add(arr[ptr2]);
                ptr2++;
            }
        }
        while (ptr1<=mid){
            temp.add(arr[ptr1]);
            ptr1++;
        }
        while (ptr2<=high){
            temp.add(arr[ptr2]);
            ptr2++;
        }
        int n=temp.size();
        int ind=0;
        for (int i=low;i<=high;i++){
            arr[i]=temp.get(ind++);
        }
    }
    private void mergesort(int[] arr, int low, int high){
        if (low>=high) return;
        int mid=low+(high-low)/2;
        mergesort(arr,low,mid);
        mergesort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;
    }
}

