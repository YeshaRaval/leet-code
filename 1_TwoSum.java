/*  
Given Inputs: 
1. nums: array of int 
2. target: int
Required Output : array of indices such that nums[i] + nums[j] = target 
Example :
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
*/

/* Approach 1 : Double loop 
1. Loop over nums first you get nums[i]
2. Loop over nums starting from i+1, you get nums[j]
3. Check if nums[i]+nums[j] = target 

Time Complexity : O(n^2)                  
1. Outer loop - n-1          
2. Inner Loop - n-i-1
3. Calculation - n*n - O(n^2) 

Space Complexity - O(1) - because we are just using one variable to store result
*/

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2]; // initializing an array of size 2 

        for (int i=0; i<nums.length-1; i++){ // outer loop
            for (int j=i+1; j<nums.length; j++){ // inner loop
               if (nums[i] + nums[j] == target) { // condition
                res[0] = i;
                res[1] = j;
                return res; // return statement
               }
            }
        } 

    return new int[0]; // edge case if there is no solution
    }
}

/*
Approach 2 : Hash Map 
1. Initialize an empty Hash Map
2. Iterate over the array, we get nuns[i]
3. Initialize x and x = target - nums[i]
4. If x is in Hash Map return index of x and i
5. Else push nums[i],[i] into hash map 

Time Complexity : O(n) - single loop 
Space Complexity - O(n) - because we use hash map to store values 
*/

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer> map = new HashMap<>(); // empty hash map intialization
       
      for (int i = 0; i < nums.length; i++){
            int x = target - nums[i]; // logic statement 
            
            if (map.containsKey(x)){
                return new int[]{map.get(x),i};
            }

            map.put(nums[i],i);
       }
       return new int[0]; // edge case if there is no solution
    }
}


/* 
Conclusion : 
If you want your approach to be time efficient then use Approach 1: 
If you want your approach to be space efficient then use Approach 2:
*/
