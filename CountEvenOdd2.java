public class CountEvenOdd2 {
    //int[] - 2 size
    //int [] arr = new int[2];
    //int arr[] = new int[2]; (fill with 0)
    //int arr[] = {10,20};
    static int[] countEvenOdd(int range){
        //base case
        if(range == 0){
            int[] result = new int[2]; //fill with 0 
            // arr[0] - evenCount , arr[1] - oddCount
            return result;
        }
        //small problem
        int[] result = countEvenOdd(range-1);
        //logic
        if(range % 2 == 0){
            result[0] = result[0] + 1;
        }else{
            result[1] = result[1] + 1;
        }
        return result;
    }
    public static void main(String[] args) {
        int [] arr = countEvenOdd(10);
        System.out.println("Even : " + arr[0] + "  Odd : " + arr[1]);
    }
}
