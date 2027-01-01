class Solution {
    public int search(int[] nums, int target) {
        // int index = 0;
        // int start =0;
        // int end = nums.length-1;
        // int mid=0;
        // int size = nums.length-1;
        // while(start<=end){
        //     mid =(start+end)/2;
        //     int next= (mid+1)% size;
        //     int rev = (mid-1+size)%size;
        //     if( nums[mid]<= nums[rev] && nums[mid]<= nums[next]){
        //         index = mid;
        //         break;
        //     }else if(nums[start]<= nums[mid]){
        //         start = (mid+1)%size;
        //     }else{
        //         end = (mid-1+size)%size;
        //     }
        // }
        // System.out.println(index);
        // int left = 0;
        // int right = size;
        // // int right_arr = search(nums);
        // return index;

        int left =0;
        int right = nums.length-1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(target == nums[mid]) return mid;

            if(nums[left] <= nums[mid]){
                if(nums[left] <= target && target <= nums[mid]){
                 right = mid-1;
                }else {
                left = mid+1;
                }
            }else {
                
                if(nums[mid] <= target && target <= nums[right]){
                    left = mid+1;
                }else {
                    right = mid-1;
                }
         }

        
    }
    return -1;
    }
}
