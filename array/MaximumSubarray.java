public class MaximumSubarray {
    
    // use static function 
    static int maxSub(int arr[])
    {
        int max_sum=0;
        int current_sum=0;
        int n = arr.length;

        for(int i=0; i<n; i++)
        {
            current_sum = current_sum + arr[i];
            if(current_sum < 0)
            {
                current_sum = 0;
            }
            if(current_sum > max_sum)
            {
                max_sum = current_sum;
            }
        }
        return max_sum;
    }

    public static void main(String[] args) {
        int[] arr = {-3,1,-8,12,0,-3,5,-9,4};
        System.out.println("maximum subarray is: " +maxSub(arr));
    }
}


/* To understand the kadane's algorithm, lets consider an array Array = [-3, 1, -8, 12, 0, -3, 5, -9, 4] 
and discuss each step taken to find the maximum sum of all positive contiguous subarray.
-3,1,-8,12,0,-3,5,-9,4
          12+0+(-3)+5 = 14

Algo-->

  max_sum = current_sum = 0

  Step 1: i = 0, Array[0] =  -3
  current_sum = current_sum + (-3) = -3
  Set current_sum = 0 because current_sum < 0

  Step 2: i = 1, Array[0] =  1
  current_sum = current_sum + 1 = 1
  update max_sum = 1 because current_sum > max_sum

  Step 3: i = 2, Array[0] =  -8
  current_sum = current_sum + (-8) = -7
  Set current_sum = 0 because current_sum < 0

  Step 4: i = 3, Array[0] =  12
  current_sum = current_sum + 12 = 12
  update max_sum = 12 because current_sum > max_sum

  Step 5: i = 4, Array[0] =  0
  current_sum = current_sum + 0 = 12

  Step 6: i = 5, Array[0] =  -3
  current_sum = current_sum + (-3) = 9

  Step 7: i = 6, Array[0] =  5
  current_sum = current_sum + 5 = 14
  update max_sum = 14 because current_sum > max_sum

  Step 8: i = 7, Array[0] =  -9
  current_sum = current_sum + (-9) = 5

  Step 9: i = 8, Array[0] =  4
  current_sum = current_sum + 4 = 9 
  
  Answer is 14.
  */