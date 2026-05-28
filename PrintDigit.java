public class PrintDigit {
    static void printDigit(int num){
        //base case
        if(num == 0){
            return; //stack fall
        }
        //small problem
        printDigit(num / 10);
        System.out.println(num%10); //post processing
    }
    public static void main(String[] args) {
        printDigit(12345);
    }
}
