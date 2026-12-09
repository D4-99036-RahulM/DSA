package Assignment.Assignment5;

import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer>s = new HashSet<>();
        for(int x:nums){
            if(!s.add(x)){
                return true;
            }            
        }
        return false;
    }
}

public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
