class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();

        for(int i=0 ;i<tokens.length ;i++){
            char ch = tokens[i].charAt(0) ;

            if(ch=='+'){
                int a = st.pop();
                int b = st.pop();
                st.push(a+b);
            }
            else if(ch=='-' && tokens[i].length()==1){
                int a =st.pop();
                int b =st.pop();
                st.push(b-a);
            }
            else if(ch=='*'){
                int a =st.pop();
                int b =st.pop();
                st.push(b*a);
            }
            else if(ch=='/'){
                int a =st.pop();
                int b =st.pop();
                st.push(b/a);
            }
            else{
                int a = Integer.parseInt(tokens[i]);
                st.push(a);
            }
        }
        return st.peek();
    }
}
