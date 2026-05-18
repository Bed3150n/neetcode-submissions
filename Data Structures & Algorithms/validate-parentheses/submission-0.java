class Solution {
    public boolean isValid(String s) {
        Stack<Character>charStack = new Stack<>();
        for(char c : s.toCharArray()){
            if(c=='('||c=='['||c=='{'){
                charStack.push(c);
            }
            else{
                if(charStack.isEmpty()){
                    return false;
                }
                char top = charStack.pop();
                if(c==')'&& top!='('){
                    return false;
                }
                if(c==']'&& top!='['){
                    return false;
                }
                if(c=='}'&& top!='{'){
                    return false;
                }
            }
        }
        return charStack.isEmpty();
    }
}
