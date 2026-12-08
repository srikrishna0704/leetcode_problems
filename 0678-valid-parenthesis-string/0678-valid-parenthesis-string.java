class Solution {
    public boolean checkValidString(String s) {
        int n=s.length();
        Stack<Integer> op=new Stack<>();
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                op.push(i);
            }
            else if(ch=='*'){
                st.push(i);
            }
            else{
                if(!op.empty())op.pop();
                else if(!st.empty())st.pop();
                else return false;
            }
        }
        while(!op.empty()){
            if(st.empty())return false;
            else if(st.peek()>op.peek()){
                st.pop();
                op.pop();
            }
            else{
                return false;
            }
        }
        return true;
    }
}