class Solution {
    public int longestConsecutive(int[] nums) {
        // 1. Creating a list for the nums array:
        Set<Integer> numsSet = new HashSet<>();
        int longest = 0, streak = 0;

        // 2. Check for edge cases:
        if (nums.length == 0) return 0;
        if (nums.length == 1) return 1;

        // 3. Add the elements of nums into numsSet:
        for(int n: nums){
            numsSet.add(n);
        }

        // 4. Loop over the set:
        for (int num : numsSet) {
            int current = 0;
            // 4.1. Check if num is a start:
            if(!numsSet.contains(num - 1)){
                current = num;
                streak = 1;
                // 4.2. Loop over the sequence:
                while (numsSet.contains(current + 1)){
                current++;
                streak++;
                }
                // 4.3. Update the longest:
                longest = Math.max(longest, streak);
            } else {
                continue;
            }
        }

        // 4. Return the max(longest, streak):
        return longest;
    }
}
