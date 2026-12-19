class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int k=s.length();
        for(int i=0;sb.length()<k && i<words.length;i++){
            sb.append(words[i]);
            // if(!s.equals(sb.toString())) return false;
        }
        System.out.println(sb.toString());
        return s.equals(sb.toString());
    }
}