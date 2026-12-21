
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] freqP = new int[26];
        int[] freqS = new int[26];

        for (int i = 0; i < p.length(); i++) {
            freqP[p.charAt(i) - 'a']++;
            freqS[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(freqP, freqS)) {
            result.add(0);
        }

        for (int i = 0; i < s.length() - p.length(); i++) {
            freqS[s.charAt(i) - 'a']--;
            freqS[s.charAt(i + p.length()) - 'a']++;

            if (Arrays.equals(freqP, freqS)) {
                result.add(i + 1);
            }
        }

        return result;
    }
}
