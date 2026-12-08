class Solution {
    public boolean isValid(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='(')st.add('(');
            else if(ch=='{')st.add('{');
            else if(ch=='[')st.add('[');
            else{
                if(st.empty())return false;
                if(st.peek()=='[' && ch==']')st.pop();
                else if(st.peek()=='{' && ch=='}')st.pop();
                else if(st.peek()=='(' && ch==')')st.pop();
                else return false;
            }
        }
        if(!st.empty())return false;
        return true;
    }
}