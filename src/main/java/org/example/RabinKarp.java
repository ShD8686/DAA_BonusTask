package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Rabin-Karp с Polynomial Rolling Hash
 */
public class RabinKarp {

    private static final int PRIME_BASE = 31;
    private static final long MOD = 1_000_000_009L;

    public static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        if (m == 0 || m > n) {
            return matches;
        }

        long[] powers = computePowers(Math.max(n, m));

        long patternHash = computeHash(pattern, powers);

        long[] prefixHashes = computePrefixHashes(text, powers);

        for (int i = 0; i <= n - m; i++) {
            long currentSubstringHash = getSubstringHash(prefixHashes, powers, i, i + m - 1);

            long alignedPatternHash = (patternHash * powers[i]) % MOD;

            if (currentSubstringHash == alignedPatternHash) {
                if (verifyMatch(text, pattern, i)) {
                    matches.add(i);
                }
            }
        }

        return matches;
    }

    private static long[] computePowers(int maxLength) {
        long[] powers = new long[maxLength];
        powers[0] = 1;
        for (int i = 1; i < maxLength; i++) {
            powers[i] = (powers[i - 1] * PRIME_BASE) % MOD;
        }
        return powers;
    }

    private static long computeHash(String str, long[] powers) {
        long hash = 0;
        for (int i = 0; i < str.length(); i++) {
            hash = (hash + (str.charAt(i) - 'a' + 1) * powers[i]) % MOD;
        }
        return hash;
    }

    private static long[] computePrefixHashes(String text, long[] powers) {
        int n = text.length();
        long[] prefixHashes = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixHashes[i + 1] = (prefixHashes[i] + (text.charAt(i) - 'a' + 1) * powers[i]) % MOD;
        }

        return prefixHashes;
    }

    private static long getSubstringHash(long[] prefixHashes, long[] powers, int start, int end) {
        return (prefixHashes[end + 1] - prefixHashes[start] + MOD) % MOD;
    }

    private static boolean verifyMatch(String text, String pattern, int start) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}