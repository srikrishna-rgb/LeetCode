class MyStack {
Queue<Integer> nums;

    public MyStack() {
    nums = new ArrayDeque<>();
        }
    
    public void push(int x) {
        nums.add(x);
        int size = nums.size();
        for(int i = 0 ; i < size - 1 ; i++){
            nums.add(nums.remove());
        }
    }
    
    public int pop() {
        if(nums.isEmpty()){
            return -1;
        }
        return nums.remove();
    }
    
    public int top() {
         if(nums.isEmpty()) {
            return -1;
        }

        return nums.peek();
    }
    
    public boolean empty() {
        return nums.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */