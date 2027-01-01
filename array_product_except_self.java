var productExceptSelf = function (nums) {

    if (nums.length < 2) {
        return [1];
    }
    const n = nums.length;
    const prev = [];
    const next = [];
    const result = [];

    let prevProduct = 1;

    for (let i = 0; i < nums.length; i++) {
        if (i !== 0) {
            prevProduct = prevProduct * nums[i - 1];
        }

        prev.push(prevProduct);
    }

      console.log("prev",prev);

    let nextProduct = 1;

    for (let i = n - 1; i >= 0; i--) {
        if (i !== n - 1) {
            nextProduct = nextProduct * nums[i + 1];
        }

        next[i] = nextProduct;
    }
   
    for (let i = 0; i < n; i++) {
        result.push(prev[i] * next[i]);
    }

    return result;

};


// Time Complexity : O(n)
// Space Complexity : O(n)


// --------------------------------------------------> Optimal Approach ---------------------------------------------------

var productExceptSelf = function (nums) {

    if (nums.length < 2) {
        return [1];
    }
    const n = nums.length;
  
    const result = [];

    let prevProduct = 1;

    for (let i = 0; i < nums.length; i++) {
        if (i !== 0) {
            prevProduct = prevProduct * nums[i - 1];
        }

        result.push(prevProduct);
    }

    

    let nextProduct = 1;

    for (let i = n - 1; i >= 0; i--) {
        if (i !== n - 1) {
            nextProduct = nextProduct * nums[i + 1];
        }

        result[i] =  result[i]*nextProduct;
    }
   

    return result;

};

// Time Complexity : O(n)
// Space Complexity : O(1)


