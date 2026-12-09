package Assignment.Assignment8;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Q3 {
	
	class Solution {
	    public int[] topKFrequent(int[] nums, int k) {
	        
	        Map<Integer, Integer> dict = new HashMap<>();
	        for(int n:nums){
	            dict.put(n,dict.getOrDefault(n,0)+1);
	        }

	        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> dict.get(a) - dict.get(b));

	        for (int key : dict.keySet()) {
	            minHeap.add(key);
	            if (minHeap.size() > k) {
	                minHeap.poll(); 
	            }
	        }

	        int[] result = new int[k];
	        for (int i = k - 1; i >= 0; i--) {
	            result[i] = minHeap.poll();
	        }
	        
	        return result;

	        



	    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
