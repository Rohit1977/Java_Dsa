class Solution {
    public static void function(StringBuilder str, int i, int j){
        int length = str.length();
        if(length == 0 || length == 1 || j >= length){
            return;
        }
        if(str.charAt(i) == str.charAt(j)){
            str.delete(i,j+1);
            if(i==0 && j==1){
                function(str,i,j);
            }else if(i==0 && j!=1){
                function(str,j, j+1);
            }else{
                function(str,i-1,j-1);
            }
        }
        else{
            function(str,j,j+1);
        }
    }
    public String removeDuplicates(String s) {
         StringBuilder str = new StringBuilder(s);
         function(str,0, 1);
         return str.toString();
    }
}