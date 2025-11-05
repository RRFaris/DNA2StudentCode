import static java.lang.Math.max;

/**
 * DNA
 * <p>
 * A puzzle created by Zach Blick
 * for Adventures in Algorithms
 * at Menlo School in Atherton, CA
 *</p>
 * <p>
 * Completed by: Ryan Faris
 *</p>
 */

public class DNA {
    private static final int RADIX = 4;

    public static int STRCount(String sequence, String STR) {
        int seqLength = sequence.length();
        int strLength = STR.length();

        // Initialized outside of for-loop because power function takes a lot of time
        long power = (long) Math.pow(RADIX, strLength-1);

        int max = 0;
        int count = 0;

        // Get initial hashes of STR and the first part of the sequence
        long strHash = hash(STR);
        long seqHash = hash(sequence.substring(0, strLength));

        for (int i = strLength; i < seqLength; i++) {
            // Check for consecutive appearances
            if (strHash == seqHash) {
                count++;
                max = Math.max(max, count);

                seqHash = hash(sequence.substring(i, i + strLength));
                i+= strLength - 1;
            }
            else {
                // Edge case
                if (count > 0) {
                    // Go back to the last matched sequence, and slide hash to the right once
                    i -= strLength - 1;
                    seqHash = hash(sequence.substring(i - strLength + 1, i + 1));
                    count = 0;
                } else {
                    // Slide sequence hash over
                    seqHash = (seqHash - (sequence.charAt(i-strLength) * power));
                    seqHash = (seqHash * RADIX) + sequence.charAt(i);
                }
            }
        }

        // Check the final portion of the sequence for a match
        if (strHash == seqHash) {
            count++;
            max = Math.max(max, count);
        }

        return max;
    }

    // Horner's method
    public static long hash(String t) {
        long hash = 0;
        for (int i = 0; i < t.length(); i++) {
            hash = (hash * RADIX + t.charAt(i));
        }
        return hash;
    }
}
