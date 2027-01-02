class Solution {
    public int secondHighest(String s) {
        int f=-1,sc=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int v=Character.getNumericValue(c);
                if(f<v){
                    sc=f;
                    f=v;
                }
                else if(sc<v && v!=f){
                    sc=v;
                }
            }
        }
        return sc;
    }
}