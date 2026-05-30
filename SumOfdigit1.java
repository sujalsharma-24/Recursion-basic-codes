public class SumOfdigit1 {
    static void sumOfdigit(int num,int sum){
        //base case
        if(num == 0){
            System.out.println(sum);
            return;
        }
        int digit = num % 10;
        sum = sum + digit;
        sumOfdigit(num/10,sum);//small problem (num/10)
    }
    public static void main(String[] args) {
        sumOfdigit(123,0);
    }
}
