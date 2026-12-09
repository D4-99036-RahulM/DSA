package Assignment.Assignment5;

import java.util.HashMap;

public class Q5 {
	private class Solution {
	    public int subarraySum(int[] nums, int k) {
	        
	        HashMap<Integer,Integer>maps = new HashMap<>();
	        maps.put(0,1);

	        int n = nums.length;
	        int res = 0;
	        int sum = 0;

	        for(int i=0;i<n;i++){
	            sum += nums[i];
	            res+=maps.getOrDefault(sum-k,0);
	            maps.put(sum,maps.getOrDefault(sum,0)+1);
	        }       
	        
	        return res;
	    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
