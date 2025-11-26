class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left =0 ,right = numbers.length-1;
        int sum = 0;
        ArrayList <Integer> al = new ArrayList<>();
        while (left < right){
              sum = numbers[left] + numbers[right];
                if (sum == target){
                        // al.add(left);
                        // al.add(right);
                        return new int[]{left + 1, right + 1};
                }
                else if (sum >target){
                    right--;
                }
                else {
                    left++;
                }
        } 
        
        return new int[]{-1, -1}; 
    }
}