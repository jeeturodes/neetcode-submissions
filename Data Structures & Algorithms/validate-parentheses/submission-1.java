class Solution {
    //Assuming  other chars can be there and needs to be ignored
    public boolean isValid(String s) {
        if(s==null) //empty may be valid and odd are not valid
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
            else if (current == ')' || current == '}' || current == ']') {
                if (stack.isEmpty() || stack.pop() != current) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
