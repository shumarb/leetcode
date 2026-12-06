// Question: https://leetcode.com/problems/time-needed-to-receive-candy/description/

class TimeNeededToReceiveCandy {
    public int candyDistribution(int numAdults, int numChildren) {
        int result = 0;
        numChildren++;

        while (numChildren > 0) {
            int adultCandies = Math.min(4, numAdults);
            int childCandies = Math.min(8, numChildren);
            int remaining = 12 - adultCandies - childCandies;

            int extraChildren = Math.min(remaining, numChildren - childCandies);
            childCandies += extraChildren;
            remaining -= extraChildren;

            int extraAdults = Math.min(remaining, numAdults - adultCandies);
            adultCandies += extraAdults;

            numChildren -= childCandies;
            numAdults -= adultCandies;

            if (numChildren == 0) {
                return result;
            }

            result += 5;
        }

        return result;
    }
}
