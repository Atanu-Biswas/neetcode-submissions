class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack= new Stack<>();
        for(String str: tokens){
            if(isOparator(str)){
                int oparand2= stack.pop();
                int oparand1= stack.pop();
                switch (str){
                    case "+":
                        stack.push(oparand1+oparand2);
                        break;
                    case "*":
                        stack.push(oparand1*oparand2);
                        break;
                    case "-":
                        stack.push(oparand1-oparand2);
                        break;
                    case "/":
                        stack.push(oparand1/oparand2);
                        break;
                }
            }else{
                stack.push(Integer.parseInt(str));
            }
        }
        return stack.pop();
    }
    boolean isOparator(String str){
        return str.equals("+") || str.equals("-") || str.equals("/") || str.equals("*");
    }
}
