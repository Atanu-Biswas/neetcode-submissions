class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack= new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(isOpening(ch)){
                stack.push(ch);
            }else{
                if(!stack.isEmpty() && isMatching(stack.pop(),ch)) continue;
                return false;
            }
        }
        return stack.size()==0;
    }
    boolean isOpening(char ch){
        return ch=='(' || ch=='{' || ch=='[';
    }
    boolean isMatching(char a, char b){
        return (a=='(' && b==')') || (a=='{' && b=='}') || (a=='[' && b==']');
    }
}
