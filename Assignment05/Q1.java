package Assignment.Assignment5;

import java.util.HashMap;
import java.util.Scanner;

public class Q1 {

	HashMap<String,Integer> maps= new HashMap<>();
	Scanner input = new Scanner(System.in);
	
	public void main(String[] args) {
		System.out.print("Enter the String --> ");
		String str = input.nextLine();
		
		
		String pqr[] = str.split(" ");
		int n = pqr.length;
		
		
		for(int i =0;i<n;i++) {
			
			String t = pqr[i];
			
			if(maps.containsKey(t)){
				int temp = maps.get(t);
				temp++;
				maps.put(t, temp);					
			}
			else {
				maps.put(t, 1);
			}
		}
		
		System.out.println(maps);
		input.close();

	}

}
