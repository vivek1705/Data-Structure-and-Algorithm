Certainly! I’ll explain each function in your code in detail, providing the breakdown for how they work, similar to the previous explanation.

---

```java
public static int findMax(int[] arr) {
    int max = arr[0];
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] > max) {
            max = arr[i];
        }
    }
    return max;
}
```

### Explanation of `findMax` function

- **Purpose**: Finds the maximum value in an integer array.
- **Step-by-Step**:
  1. Initializes `max` with the first element `arr[0]`.
  2. Iterates through the rest of the array. If any element is greater than `max`, it updates `max` to that element.
  3. Returns `max` after completing the loop, which now holds the largest element in the array.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function would return `8`, as it is the largest value.

---

```java
public static int findMin(int[] arr) {
    int min = arr[0];
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] < min) {
            min = arr[i];
        }
    }
    return min;
}
```

### Explanation of `findMin` function

- **Purpose**: Finds the minimum value in an integer array.
- **Step-by-Step**:
  1. Initializes `min` with the first element `arr[0]`.
  2. Iterates through the rest of the array. If any element is smaller than `min`, it updates `min` to that element.
  3. Returns `min` after completing the loop, which now holds the smallest element in the array.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function would return `2`, as it is the smallest value.

---

```java
public static int calculateSum(int[] arr) {
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
        sum = sum + arr[i];
    }
    return sum;
}
```

### Explanation of `calculateSum` function

- **Purpose**: Calculates the sum of all elements in an integer array.
- **Step-by-Step**:
  1. Initializes `sum` to `0`.
  2. Iterates through the array, adding each element to `sum`.
  3. Returns `sum` after the loop completes.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function would return `25`, as it is the sum of all elements.

---

```java
public static double calculateAverage(int[] arr) {
    int sum = calculateSum(arr);
    return (double) sum / arr.length;
}
```

### Explanation of `calculateAverage` function

- **Purpose**: Calculates the average of all elements in an integer array.
- **Step-by-Step**:
  1. Calls the `calculateSum` function to get the total sum of elements in the array.
  2. Divides the sum by the number of elements (`arr.length`).
  3. Returns the result as a `double` to include any decimal points.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function would return `5.0`, as it is the average.

---

```java
public static void reverseArray(int[] arr) {
    int start = 0, end = arr.length - 1;
    while (start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
}
```

### Explanation of `reverseArray` function

- **Purpose**: Reverses the elements in the array.
- **Step-by-Step**:
  1. Initializes `start` at the beginning of the array and `end` at the last element.
  2. Swaps the elements at `start` and `end` and then moves `start` forward and `end` backward until `start` is no longer less than `end`.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function changes it to `{8, 2, 7, 5, 3}`.

---

```java
public static void sortArray(int[] arr) {
    Arrays.sort(arr);
}
```

### Explanation of `sortArray` function

- **Purpose**: Sorts the elements of the array in ascending order.
- **Step-by-Step**:
  - Uses `Arrays.sort(arr)` to arrange all elements from smallest to largest.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}`, the function changes it to `{2, 3, 5, 7, 8}`.

---

```java
public static boolean searchElement(int[] arr, int key) {
    for(int i = 0; i < arr.length; i++) {
        if(arr[i] == key) {
            return true;
        }
    }
    return false;
}
```

### Explanation of `searchElement` function

- **Purpose**: Searches for a given element (`key`) in the array.
- **Step-by-Step**:
  1. Loops through each element in `arr`.
  2. If it finds an element equal to `key`, it returns `true`.
  3. If it finishes the loop without finding `key`, it returns `false`.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8}` and `key = 7`, the function would return `true`.

---

```java
public static int countOccurences(int[] arr, int key) {
    int count = 0;
    for(int i = 0; i < arr.length; i++) {
        if(arr[i] == key) {
            count++;
        }
    }
    return count;
}
```

### Explanation of `countOccurrences` function

- **Purpose**: Counts the number of times a given element (`key`) appears in the array.
- **Step-by-Step**:
  1. Initializes `count` to `0`.
  2. Loops through each element in `arr`. If an element equals `key`, it increments `count`.
  3. Returns `count` after the loop finishes.
  
- **Example**:
  - For an array `{3, 5, 7, 2, 8, 7}` and `key = 7`, the function would return `2`.

---

Each function is designed to perform a specific operation on the array `arr`, either manipulating its elements or providing some property (like max, min, or sum). The `main` method gathers input from the user, prints the original array, and then calls these functions to showcase their outputs.