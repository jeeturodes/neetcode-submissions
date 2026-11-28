class Solution {
    //Assuming no other chars
    public boolean isValid(String s) {
        if(s==null || s.length() % 2 != 0) //empty may be valid and odd are not valid
            return false;
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0; i<s.length(); i++) {
            char current = s.charAt(i);
            if(current == '(')
                stack.push(')');
            else if(current == '{')
                stack.push('}');
            else if(current == '[')
                stack.push(']');
            else {
                if(stack.isEmpty() || stack.pop() != current) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
