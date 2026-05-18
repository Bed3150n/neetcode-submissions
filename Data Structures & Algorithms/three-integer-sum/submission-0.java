class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> threeList= new HashSet<>();
        for(int i = 0;i<nums.length;i++){
            for(int j = i+1; j<nums.length;j++){
                for(int k = j+1;k<nums.length;k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k]);
                        threeList.add(temp);
                    }
                }
            }
        }
        return new ArrayList<>(threeList);
    }
}
