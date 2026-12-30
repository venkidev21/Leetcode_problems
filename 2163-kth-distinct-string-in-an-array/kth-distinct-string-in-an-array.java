class Solution {
    public String kthDistinct(String[] arr, int k) {
        String curr=arr[0];
        Map<String,Integer> mp=new LinkedHashMap<>();
        
        for(String s:arr){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
         System.out.println(mp);
        int i=0;
        for(String s:mp.keySet()){
            if( mp.get(s)==1){
                i++;
            }
            curr=s;
            if(i==k){
                return curr;
            }
        }
       
        
        return "";
    }
}