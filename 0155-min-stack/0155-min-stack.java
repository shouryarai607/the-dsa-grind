class MinStack {
    Stack <Long> s = new Stack<>();
    long minVal;

    public MinStack() {
        
    }
    
    public void push(int val) {
        if(s.isEmpty()){
            s.push((long)val);
            minVal = val;
        }else{
            if(val < minVal){
                s.push(2L*val - minVal);
                minVal = val;
            }else{
                s.push((long)val);
            }
        }
        
    }
    
    public void pop() {
        long top = s.pop();
        if(top < minVal){
            minVal = 2*minVal - top;
        }
    }
    
    public int top() {
        long top = s.peek();
        if(top < minVal){
            return (int)minVal;
        }
        return (int)top;
    }
    
    public int getMin() {
        return (int)minVal;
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