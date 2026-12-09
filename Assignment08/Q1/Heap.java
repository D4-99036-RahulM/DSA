package Assignment.Assignment8.Q1;

import java.util.Arrays;

public class Heap {
	int arr[];
	int SIZE;
	
	public Heap(int size) {
		arr = new int[size+1];
		SIZE = 0;		
	}
	
	public void addElement(int val) {
		SIZE++;
		arr[SIZE]=val;
		
		int ci = SIZE;
		int pi = ci/2;
		
		while(pi>0) {
			if(arr[pi]<arr[ci]) {
				break;
			}
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			
			ci = pi;
			pi = ci/2;
		}
	}
	
	public int delete() {
		int ret = arr[1];
		arr[1] = arr[SIZE];
		SIZE--;
		int pi = 1;
		int ci = pi*2;
		
		while(ci<=SIZE) {
			if(ci+1<=SIZE  && arr[ci+1]<arr[ci]) {
				ci = ci+1;
			}
			
			if(arr[pi]<arr[ci]) {
				break;
			}
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			
			pi = ci;
			ci = pi*2;
			
			
		}
		return ret;
	}
	
	public void printarr() {
		System.out.println(Arrays.toString(arr));
	}
}
