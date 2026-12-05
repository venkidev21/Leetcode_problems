class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
                
            }
            else if((c=='a' && st.peek()=='z') 
                    ||(c=='z' && st.peek()=='a'))  st.pop();
            else if(st.peek()==(char)(c-1) ||
                     st.peek()==(char)(c+1) ){
                        st.pop();
                     }
            else{
                st.push(c);
            }

        }


        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}