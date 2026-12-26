class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       HashSet<Integer> set=new HashSet<>();
       for(int nums:bulbs){
            if(set.contains(nums)){
                set.remove(nums);
            }
            else{
                set.add(nums);

            }

       }

        List<Integer> res = new ArrayList<>(set);
        Collections.sort(res);

        return res;    
    }
}
