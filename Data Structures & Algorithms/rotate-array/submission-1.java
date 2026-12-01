class Solution {
    public void rotate(int[] nums, int k) {
        
        int tmp;
        for(int i=0; i<k; i++){
           change(nums);
        }
    }
    private void change(int[] arr){
        int tmp = arr [arr.length-1];
        int prev = arr[0];
        for(int i=1; i<arr.length; i++){
            int a = arr[i];
            arr[i] = prev;
            prev = a;
        }
        arr[0]=tmp;
    }

}