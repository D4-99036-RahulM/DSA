package Assignment.Assignment6;

import java.util.Arrays;

public class Q1 {
	public void reverseInsertionSort(int arr[]) {
		int n = arr.length;
		for(int i = 1;i<n;i++) {
			int temp = arr[i];
			int j;
			for(j = i-1;j>=0;j--) {
				if(arr[j]<temp) {
					arr[j+1]=arr[j];
				}
				else {
					break;
				}
			}
			arr[j+1]=temp;
		}
		
		
		}
		
		
	
	public void main(String[] args) {
		int arr[] = {55, 44, 22, 66, 11, 33};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));
		reverseInsertionSort(arr);
		System.out.println("Array after sort : " + Arrays.toString(arr));

	}

}
