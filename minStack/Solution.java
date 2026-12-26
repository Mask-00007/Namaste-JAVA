package minStack;

import java.util.Stack;

public class Solution {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    public Solution() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int value) {
        stack.push(value);

        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    public void pop() {
        if (stack.peek().equals(minStack.peek())) {
            minStack.pop();
        }

        stack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }

    public static void main(String[] args) {

        Solution obj = new Solution();

        obj.push(-2);
        obj.push(0);
        obj.push(-3);

        System.out.println(obj.getMin());

        obj.pop();

        System.out.println(obj.top());
        System.out.println(obj.getMin());
    }
}