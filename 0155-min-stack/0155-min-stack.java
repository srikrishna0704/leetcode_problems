class MinStack {
    Stack<Integer> st=new Stack<>();
    Stack<Integer> st2=new Stack<>();
    public MinStack() {
         st=new Stack<>();
         st2=new Stack<>();
    }
    
    public void push(int value) {
        st.push(value);
        if(st2.empty() || value<=st2.peek())st2.push(value);
    }
    
    public void pop() {
        if(st.peek().equals(st2.peek()))st2.pop();
        st.pop();
    }
    
    public int top() {
       return st.peek();
    }
    
    public int getMin() {
        return st2.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */