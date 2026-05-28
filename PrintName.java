public class PrintName {
    static void printName(int num){
        //Recursion Stop 
        //Termination case / Base Case
        if(num == 0){
            return; //exit from the current function
        }
        //Pre processing
        System.out.println("Sujal " + num); //logic
        //num - 1 (Small problem) + Recursion
        printName(num - 1); //recursion call end of the function
        //Post processing
        System.out.println("Sharma "+ num);
    } //End Bracket(tail)
    public static void main(String[] args) {
        printName(5);
    }
}
