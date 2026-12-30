class Solution {
    static int ans;
    public int solution(int n) {
        ans = 0;
        
        fibo(n);
        return ans;
    }
    static void fibo(int n) {
        int prev1 = 0;
        int prev2 = 1;
        for(int i=2; i<=n; i++) {
            ans = (prev1 + prev2) % 1234567;
            prev1 = prev2;
            prev2 = ans;
        }
    }
}