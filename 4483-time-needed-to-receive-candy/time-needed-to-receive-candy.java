class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
    /*     long c = (long) numChildren + 1;  
        long k = numAdults / 4;           
        long r = numAdults % 4;            
        if (c <= 8 * k) {
            return (int) (5 * ((c + 7) / 8 - 1));
        }
        c -= 8 * k;
        long cap = 12 - r;
        if (c <= cap) {
            return (int) (5 * k);
        }
        c -= cap;
        long extra = (c + 11) / 12;
        return (int) (5 * (k + extra));  */
        int adults = numAdults;
        int children = numChildren + 1; // Including Bob
        int time = 0;
        while (children > 0) {
            int adultCandy = Math.min(adults, 4);
            int childCandy = Math.min(children, 8);
            int extra = (4 - adultCandy) + (8 - childCandy);
            adults -= adultCandy;
            children -= childCandy;

            int extraAdults = Math.min(adults, extra);
            adults -= extraAdults;
            extra -= extraAdults;

            int extraChildren = Math.min(children, extra);
            children -= extraChildren;
            if (children == 0) {
                return time;
            }
            time += 5;
        }
        return time;
    }
}