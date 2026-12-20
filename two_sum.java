// Brute Force Approach in Javascript
    
var twoSum = function (nums, target) {

    if (!Array.isArray(nums) || nums.length < 2) return [];
    const n = nums.length;

    for (let i = 0; i < n - 1; i++) {

        for (let j = i + 1; j < n; j++) {
            if (nums[i] + nums[j] === target) return [i, j];
        }
    }

    return [];

};

// Time Complexity : O(n^2);
// Space Complexity : O(1)


// ---------------->---------------->---------------->---------------->---------------->---------------->---------------->---------------->
// Optimal approach using javascript

var twoSum = function (nums, target) {



    if (!Array.isArray(nums) || nums.length < 2) return [];
    const n = nums.length;

    const track = new Map();

    for (let i = 0; i < n; i++) {

        track.set(nums[i], i);
    }

    for(let i=0; i<n; i++){
        const deficit = target - nums[i];
        const j = track.get(deficit);

        if(j !== undefined){

            if(i!==j){
                return [i,j]
            }
        }
    }

    return [];

};

// Time Complexity : O(n);
// Space Complexity : O(n)


// ---------------->---------------->---------------->---------------->---------------->---------------->---------------->---------------->
// Optimal approach using java

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        
     HashMap<Integer,Integer> map = new HashMap<>();

     for(int i=0; i<nums.length; i++){
         map.put(nums[i],i);
     }

     for(int i=0; i<nums.length; i++){
         int num=nums[i];
         int rem = target-num;

         if(map.containsKey(rem)){
             
             int index = map.get(rem);
             if(index==i)continue;
             int arr[] = {i,index};
             return arr;
         }
     }
      return null;
    }
}

Time Complexity = BigO(n)
Space Complexity = BigO(n)
