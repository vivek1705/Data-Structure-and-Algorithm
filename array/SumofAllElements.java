public class SumofAllElements {
    public static void main(String[] args) {

        int arr[] = {1, 9, 3, 10, 7};
        int sum = 0;

        System.out.print("Array elements are : ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
            sum = sum + arr[i];
        }
        System.out.println();
        System.out.println("Sum of all elements are : " +sum);
    }
}
