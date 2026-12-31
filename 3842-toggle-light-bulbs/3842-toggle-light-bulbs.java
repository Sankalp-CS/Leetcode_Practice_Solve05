class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        for(int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);
            arr[bulb] = !arr[bulb];
        }
        List<Integer> lst=new ArrayList<>();
        for(int i=0;i<101;i++){
            if(arr[i]){
                lst.add(i);
            }
        }
        return lst;
    }
}