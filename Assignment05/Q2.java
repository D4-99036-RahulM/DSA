package Assignment.Assignment5;

import java.util.HashMap;

public class Q2 {
	HashMap<Integer,Integer> maps= new HashMap<>();
	
	int a[] = new int[] {1,2,3,4,5,6,7,8,9,10,1,2,4,2,4,1,5,2,1,5,2,4,5,4,4,4,7};
	public void main(String[] args) {
		int n  = a.length;
		for(int i =0;i<n;i++) {
			int temp = maps.getOrDefault(a[i],-1);
			if(temp==-1) {
				maps.put(a[i], 1);
			}
			else {
				maps.put(a[i],++temp);
			}
			
		}
		
		int maxKey = -1;
		int maxFrequency = 0;

		for (var entry : maps.entrySet()) {
		    if (entry.getValue() > maxFrequency) {
		        maxFrequency = entry.getValue();
		        maxKey = entry.getKey();
		    }
		}

		System.out.println("Element with max frequency: " + maxKey);
		System.out.println("Its frequency: " + maxFrequency);
		

	}

}
