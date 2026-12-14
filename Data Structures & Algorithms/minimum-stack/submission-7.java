class MinStack {

    Stack<Pair> stack;

    public MinStack() {
        stack= new Stack<>();
    }
    
    public void push(int val) {
        if(!stack.isEmpty()){
            if(stack.peek().min>val){
                Pair p= new Pair(val, val);
                stack.push(p);
            }else{
                Pair p= new Pair(val, stack.peek().min);
                stack.push(p);
            }
        }else{
            Pair p= new Pair(val, val);
            stack.push(p);
        }
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek().val;
    }
    
    public int getMin() {
        return stack.peek().min;
    }

    class Pair{
        int val;
        int min;
        Pair(int val, int min){
            this.val=val;
            this.min=min;
        }
    }
}
