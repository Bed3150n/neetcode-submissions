class Solution {
    public int[] productExceptSelf(int[] nums) {
        int temp = 1;
        List<Integer> numList = new ArrayList<>();
        for(int i = 0;i<nums.length;i++){
            for(int j = 0; j<nums.length;j++){
                if(i==j){
                    continue;
                }else{
                    temp = nums[j]*temp;
                }
            }
            numList.add(temp);
            temp = 1;
        }
        int[] numArr = numList.stream().mapToInt(i->i).toArray();
        return numArr;
    }
}