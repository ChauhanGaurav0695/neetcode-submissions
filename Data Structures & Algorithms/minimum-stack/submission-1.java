class MinStack {

    Stack<Integer> stack = null;
    Stack<Integer> minStack = null;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(minStack.size()==0){
            minStack.push(val);
        }else if(minStack.peek() >= val){
            minStack.push(val);
        }
    }
    
    public void pop() {
        int val = stack.pop();
        if(minStack.peek() == val){
            minStack.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        if(minStack.size() > 0){
            return minStack.peek();
        }
        return -1;
    }
}
