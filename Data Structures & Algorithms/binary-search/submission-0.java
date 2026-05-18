class Solution {
    public int search(int[] nums, int target) {
        List<Integer> intList = new ArrayList<>();
        for(int num: nums){
            intList.add(num);
        }
        return intList.indexOf(target);
    }
}
