public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        //implement code here
        String newStr = "blkh";
        for (int i = 0; i <= str.length()-1; i++){
                 // += str.substring(i , i++);
            }

        return newStr;
    }

    public int halvingSteps(int num) {
        //implement code here
        int times = 0;
        while (num <= 1){
        return 0;}
        while (num > 1){
            num = num / 2;
        times++;}
        return times;
    }

    public double factorial(int num) {
        //implement code here
         int numFact = num;
        for (int i = num; num > 0; num--){
            while (num == 0){
            return 1; }
            num--;
            numFact= numFact*num;
            }
        return numFact;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        for (int row = 1; row <= rows; row++){
            for (int col = row; col <= rows; col++){
                System.out.print(symbol );
                }
                System.out.print("\n");
            }
        
        return "\n";
    }



public static void main(String[] args) {
    Solution s = new Solution();
   // System.out.println(s.everyOtherChar("Computer"));   // should print Cmue
  // System.out.println(s.halvingSteps(30));             // should print 4
  // s.factorial(5);   // returns 120.0   (5 * 4 * 3 * 2 * 1)
   // s.factorial(0);   // returns 1.0
    System.out.print(s.rightTriangle(3, "*"));          // should print a triangle
}
}