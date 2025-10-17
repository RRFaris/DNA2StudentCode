/**
 * DNA
 * <p>
 * A puzzle created by Zach Blick
 * for Adventures in Algorithms
 * at Menlo School in Atherton, CA
 *</p>
 * <p>
 * Completed by: [YOUR NAME HERE]
 *</p>
 */

public class DNA {

    /**
     * TODO: Complete this function, STRCount(), to return longest consecutive run of STR in sequence.
     */
    public static int STRCount(String sequence, String STR) {
        int max = 0;
        int count = 0;
        for (int i = 0; i < sequence.length(); i++) {
            if (sequence.indexOf(STR) == 0) {
                count++;
                sequence = sequence.substring(STR.length());
                if (max < count)
                    max = count;
                i--;
            }
            else {
                if (!sequence.contains(STR))
                    break;
                int start = sequence.indexOf(STR);
                sequence = sequence.substring(start);
                count = 0;
            }
        }
        return max;
    }
}
