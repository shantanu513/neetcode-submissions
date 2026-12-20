class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        int n=nums.length;
        List<Integer> list=new ArrayList<>();

        for (int i=0;i<nums.length;i++){
            if(nums[i] == val)
                count+=1;
            else
                list.add(nums[i]);
        }

        for (int i=0;i<list.size();i++){
            nums[i]=list.get(i);
        }
        
        return n - count;
    }
}