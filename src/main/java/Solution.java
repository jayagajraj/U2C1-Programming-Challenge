public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}


    public String everyOtherChar(String str) {
        //implement code here
        String newStr = "";
     
       for (int iOne = 0 ; iOne < str.length(); iOne+=2){
            if(!str.substring(iOne,iOne+1).equals(" ")){
                newStr += str.substring(iOne, iOne+1);
            }
            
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
        double placeNum = num;
        while (num == 0){
            return 1.0; }
            while ( num > 1 ){
                num--;
                placeNum*=num;
            }
            return placeNum;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        String tri = "";
        for (int row = 1; row <= rows; row++){
            for (int col = 1 ; col <= row; col++){
                tri+= symbol;
            }
            tri+="\n";
        }

        return tri;
        }
    public static void main(String[] args) {
    Solution s = new Solution();
             // should print 4
    System.out.print(s.rightTriangle(3, "*"));          // should print a triangle
}
}
