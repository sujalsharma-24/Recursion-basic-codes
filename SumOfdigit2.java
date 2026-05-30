public class SumOfdigit2 {
    static int sumOfdigit(int num){
        //base case 
        if(num == 0){
            return 0;
        }
        //small problem
        /* 
        int sum = sumOfdigit(num/10);
        int digit = num % 10;
        sum = sum + digit;
        return sum;
        */
        return num % 10 + sumOfdigit(num/10);
    }
    public static void main(String[] args) {
        System.out.println(sumOfdigit(123));
    }
}
