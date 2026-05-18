class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Arrays.sort(numbers);
        int decrement = 1;
        int increment = 0;
        int low = numbers[increment];
        int high = numbers[numbers.length-decrement];
        while(low+high!=target){
            if(low+high>target){
                decrement+=1;
                high = numbers[numbers.length-decrement];
            }else if(low+high<target){
                increment+=1;
                low=numbers[increment];
            }else{
                continue;
            }
        }
        int[] value = {increment + 1, numbers.length - decrement + 1};
        return value;
    }
}
