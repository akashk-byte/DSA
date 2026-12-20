class Solution {
    public int fun(int n){
            int sum =0;
            while(n>0){
                int d = n%10;
                sum = (sum+(d*d));
                n = n/10;
            }
            return sum;
    }
    public boolean isHappy(int n) {
        int fast=n;
        int slow=n;
        while(true){
            fast = fun(fun(fast));
            slow = fun(slow); 
        
        if(fast==1){
            return true;
        }
        
        if(slow==fast){
            return false;
        }
    }
}
}