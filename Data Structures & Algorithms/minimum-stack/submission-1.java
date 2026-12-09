class MinStack {
    Stack<Integer>st;
    Stack<Integer>minst;
    int min;
    public MinStack() {
        st=new Stack<>();
        minst=new Stack<>();
        min=Integer.MAX_VALUE;
    }
    
    public void push(int val) {
       
        st.push(val);
        if(minst.isEmpty()){
        minst.push(val);
        }
        else{
            minst.push(Math.min(val,minst.peek()));
        }
    }
    
    public void pop() {
        minst.pop();
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minst.peek() ;
    }
}
