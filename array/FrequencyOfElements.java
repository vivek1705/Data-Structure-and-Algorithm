public class FrequencyOfElements {

    public static void main(String[] args) {

        int arr[] = {2, 3, 2, 5, 3, 2, 4};

        int n = arr.length;

        boolean visited[] = new boolean[n]; // to mark elements already counted

        System.out.println("Frequency of each element:");

        for(int i = 0; i < n; i++) {

            if(visited[i] == true) {
                continue; // skip already counted elements
            }

            int count = 1;

            for(int j = i + 1; j < n; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }
}

/*
==================== DRY RUN ====================

Array:
{2, 3, 2, 5, 3, 2, 4}

visited[] initially:
{false, false, false, false, false, false, false}

-----------------------------------------------
i = 0 → arr[0] = 2
count = 1
Compare with arr[1] = 3 → no
Compare with arr[2] = 2 → yes → count = 2 → visited[2] = true
Compare with arr[3] = 5 → no
Compare with arr[4] = 3 → no
Compare with arr[5] = 2 → yes → count = 3 → visited[5] = true
Compare with arr[6] = 4 → no
Print: 2 occurs 3 times

visited[] = {false, false, true, false, false, true, false}

-----------------------------------------------
i = 1 → arr[1] = 3
count = 1
Compare with arr[2] = 2 → no
Compare with arr[3] = 5 → no
Compare with arr[4] = 3 → yes → count = 2 → visited[4] = true
Compare with arr[5] = 2 → no
Compare with arr[6] = 4 → no
Print: 3 occurs 2 times

visited[] = {false, false, true, false, true, true, false}

-----------------------------------------------
i = 2 → visited[2] = true → skip

i = 3 → arr[3] = 5
Compare with arr[4..6] → no matches
Print: 5 occurs 1 time

i = 4 → visited[4] = true → skip

i = 5 → visited[5] = true → skip

i = 6 → arr[6] = 4
Compare with arr[7..] → none
Print: 4 occurs 1 time

-----------------------------------------------
Final Output:
2 occurs 3 times
3 occurs 2 times
5 occurs 1 time
4 occurs 1 time

================================================
*/
