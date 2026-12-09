package Assignment.Assignment5;

public class Q7 {
	class Solution {
	    public int minSubArrayLen(int target, int[] nums) {
	        int left = 0;
	        int right = 0;

	        int n = nums.length;
	        int sz = Integer.MAX_VALUE;
	        int sum = 0;

	        while(right<=n && left<=right){
	            
	            
	            
	            if(sum>=target){
	                int temp = right-left;
	                if(temp<sz){
	                    sz = temp;                    
	                }
	                sum-=nums[left];
	                left++;
	                               
	            } 
	            else if(right==n){
	                right++;
	            }           
	            else if(sum<target){ 
	                                
	                sum+=nums[right];
	                right++;                
	            }
	            
	            
	            
	        }
	        return sz==Integer.MAX_VALUE?0:sz;


	    }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
