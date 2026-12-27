// brute force 


var topKFrequent = function (nums, k) {

    if (nums.length == 1) return nums;

    let result = [];

    const track = new Map();
    for (let i = 0; i < nums.length; i++) {
        track.set(nums[i], (track.get(nums[i]) || 0) + 1)
    }

    const mapEntries = Array.from(track.entries());


    mapEntries.sort((a, b) => {

        if (a[1] === b[1]) {
            return b[0] - a[0];
        }

        return b[1] - a[1];

    })

    for (let i = 0; i < k; i++) {

        const entry = mapEntries[i];

        result.push(entry[0]);

    }

    return result;
};

// TC : O(n + k log k)
// SC : O(n)

// ------------------->------------------->------------------->------------------->------------------->------------------->

// Optimal Approach:


var topKFrequent = function (nums, k) {
    
    let result = [];

    const freqMap = new Map();
    for (let i = 0; i < nums.length; i++) {
        freqMap.set(nums[i], (freqMap.get(nums[i]) || 0) + 1)
    }

    const freqArray = Array.from({length:nums.length+1},()=>[]);

    for(let [char,count] of freqMap){
        freqArray[count].push(char);
    }

    for(let i=freqArray.length-1; i>=0; i--){
        if(freqArray[i].length>0){   
        result.push(...freqArray[i]);
        if(result.length===k) return result;
        }
    }

  return result

    
};

// TC : O(n)
// SC : O(n)

