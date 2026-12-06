// Question: https://leetcode.com/problems/resulting-string-after-adjacent-removals/description/

class ResultingStringAfterAdjacentRemovals {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();
        boolean isTest = false;

        if (isTest) {
            System.out.println("s: " + s + "\n-----------------------------------");
        }
        for (char incoming: s.toCharArray()) {
            if (isTest) {
                System.out.println("incoming: " + incoming + "\n * before: " + result);
            }

            if (result.isEmpty()) {
                result.append(incoming);

            } else {
                int n = result.length();
                char last = result.charAt(n - 1);
                int absoluteDifference = Math.abs(last - incoming);

                if (absoluteDifference == 25 || absoluteDifference == 1) {
                    result.setLength(n - 1);

                } else {
                    result.append(incoming);
                }
            }

            if (isTest) {
                System.out.println(" * after: " + result + "\n");
            }
        }
        if (isTest) {
            System.out.print("-----------------------------------\nresult: " + result);
        }

        return result.toString();
    }
}
