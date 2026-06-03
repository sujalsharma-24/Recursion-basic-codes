public class ComputePower {
    static int computePower2(int num,int pow){
        if(pow==1){
            return num;
        }
        //small problem
        int result = computePower2(num,pow-1);
        return result * num;
    }
    static void computePower(int num,int pow,int result){
        //base case 
        if(pow == 0){
            System.out.println(result);
            return;
        }
        //small problem
        computePower(num, pow-1, result * num);
    }
    public static void main(String[] args){
        //computePower(3,5, 1);
        int r = computePower2(5, 3);
        System.out.println(r);
    }
}
