class Solution {
    public boolean isPerfectSquare(int num) {
        long low = 0;
        long high = num;
        while(low<=high){
            long mid = low+(high-low)/2;
            long sqr = mid*mid;
            if( sqr>num){
                high = mid-1;
            }
            else if ( sqr<num){
                low=mid+1;
            }
            else{
                return true;
            }
        }
        return false;
    }
}