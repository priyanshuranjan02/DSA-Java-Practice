/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */

import java.util.*;

class Solution {
    public NestedInteger deserialize(String s) {

        // Case 1: Input is a single integer
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }

        Deque<NestedInteger> stack = new ArrayDeque<>();

        int i = 0;
        int n = s.length();

        while (i < n) {
            char c = s.charAt(i);

            if (c == '[') {
                stack.push(new NestedInteger());
                i++;
            }

            else if (c == ']') {
                NestedInteger current = stack.pop();

                if (stack.isEmpty()) {
                    return current;
                }

                stack.peek().add(current);
                i++;
            }

            else if (c == ',') {
                i++;
            }

            else {
                // Parse positive or negative integer
                int start = i;

                if (c == '-') {
                    i++;
                }

                while (i < n && Character.isDigit(s.charAt(i))) {
                    i++;
                }

                int num = Integer.parseInt(s.substring(start, i));

                stack.peek().add(new NestedInteger(num));
            }
        }

        return new NestedInteger();
    }
}