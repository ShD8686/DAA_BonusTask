## Algorithm Overview

The Rabin-Karp algorithm uses polynomial rolling hash to efficiently find pattern occurrences in text. Instead of direct character comparison, it compares hash values and only verifies characters when hashes match.

## Implementation Details

### Core Components
- **Polynomial Rolling Hash**: Uses prime base 31 and modulus 1,000,000,009
- **Sliding Window**: Efficient O(1) hash recalculation for subsequent substrings
- **Collision Handling**: Character verification when hashes match

### Key Features
- Handles multiple pattern occurrences
- Robust edge case handling (empty patterns, longer patterns)
- Comprehensive test coverage

## Complexity Analysis

### Time Complexity
- **Best Case**: O(n + m) - No hash collisions
- **Average Case**: O(n + m) - Few collisions with good hash function  
- **Worst Case**: O(n × m) - All substrings have same hash (theoretical)

**Breakdown:**
- Precomputation: O(m) pattern hash + O(n) text prefix hashes
- Search: O(n) iterations with O(1) hash comparisons
- Verification: O(m) only when hashes match

### Space Complexity
- **O(n)**: Prefix hashes storage for text
- **O(max(n,m))**: Powers array for hash calculations
- **Total**: O(n)

## Code Workflow Explanation

### Main Algorithm Steps:
1. **Input Validation** - Check for empty patterns and size constraints
2. **Precomputation** - Calculate powers and pattern hash
3. **Prefix Hashing** - Compute cumulative hashes for entire text
4. **Sliding Window Search** - Compare hashes in O(1) using rolling property
5. **Verification** - Character-by-character check for hash matches

## Testing Results

Three test scenarios demonstrated algorithm effectiveness:

1. **Short String**: "hello world" → "world"; Match at position 6
2. **Medium String**: "ababcabcabababc" → "abc"; Matches at positions 2, 5, 12  
3. **Long String**: "a" + 98×"b" + "a" → "ba"; Match at position 98
