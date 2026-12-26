class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[]=new int[100+1];
        for(int i:bulbs){
            if(arr[i]==0) arr[i]=1;
            else arr[i]=0;
        }
        List<Integer> ls=new ArrayList<>();
        for(int i=1;i<101;i++){
            if(arr[i]==1) ls.add(i);
        }
        return ls;
    }
}