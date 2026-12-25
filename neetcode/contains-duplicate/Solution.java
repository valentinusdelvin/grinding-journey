//Question Link: https://neetcode.io/problems/duplicate-integer/question

class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int setSize = set.size();
        int arraySize = nums.length;

        return setSize < arraySize;
    }
}