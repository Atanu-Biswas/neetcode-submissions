class Solution {
    public boolean isPalindrome(String s) {
        char[] arr= s.toCharArray();
        char[] parsed= new char[s.length()];
        int length=0;
        for(char ch: arr){
            if(Character.isLetterOrDigit(ch)){
                parsed[length]=Character.toLowerCase(ch);
                length++;
            }
        }
        for(int i=0;i<length/2;i++){
            if(parsed[i]!=parsed[length-i-1]){
                return false;
            }
        }
        return true;
    }
}
