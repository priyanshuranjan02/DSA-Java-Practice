class Solution {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> stack = new ArrayList<>();
        for(int num : nums) {
            stack.add(num);

            while(stack.size() > 1) {
                int last = stack.get(stack.size() - 1);
                int secondLast = stack.get(stack.size() - 2);

                int g = gcd(last, secondLast);
                if(g == 1) {
                    break;
                }

                stack.remove(stack.size() - 1);
                stack.set(stack.size() - 1, (int)((long) last * secondLast / g));
            }
        }
        return stack;
    }
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}