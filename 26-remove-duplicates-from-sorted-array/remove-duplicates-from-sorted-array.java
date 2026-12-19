class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int n : set){
            list.add(n);
        }
        Collections.sort(list);
        int l = list.size();
        for(int i=0;i<l;i++){
            nums[i] = list.get(i);
        }
        return l;
    }
}