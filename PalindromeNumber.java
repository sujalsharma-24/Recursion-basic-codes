public class PalindromeNumber {
    static boolean palindromeNumber2(int num,int Reverse,int cpy){
         //base case 
        if(num==0){
            return Reverse==cpy;
        }
        int digit = num%10;
        Reverse = Reverse * 10 + digit;
        //small problem
        return palindromeNumber2(num/10, Reverse, cpy);
    }
    static void palindromeNumber(int num,int Reverse,int cpy){
        //base case 
        if(num==0){
            System.out.println(Reverse==cpy?"Palindrome":"Not Palindrome");
            return;
        }
        int digit = num%10;
        Reverse = Reverse * 10 + digit;
        //small problem
        palindromeNumber(num/10, Reverse, cpy);
    }
    public static void main(String[] args) {
        int num = 12321;
        int cpy = num;
        boolean r = palindromeNumber2(num,0, cpy);
        System.out.println(r?"Palindrome":"Not Palindrome");
    }
}
