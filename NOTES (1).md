# Complexity Notes

| Task | Time | Space | Why |
|------|------|-------|-----|
| isEven | O(1) | O(1) | No loop. One calculation. |
| largest | O(n) | O(1) | One loop. Only max is stored. |
| countPositives | O(n) | O(1) | One loop. Only count is stored. |
| reverseArray | O(n) | O(n) | One loop. The new array grows with the input. |
| removeDuplicates (ArrayList) | O(n²) | O(n) | list.contains loops inside the loop. |
| removeDuplicatesHash (LinkedHashSet) | O(n) | O(n) | Set lookup is about 1 step. Two loops side by side. |
| containsDuplicate (ArrayList) | O(n²) | O(n) | arr.contains loops inside the loop. |
| containsDuplicate2 (HashSet) |O(n) | O(n) | Set lookup is about 1 step.Two loops side by side. |
| isValidAnagram (sorting version) | O(n log n) | O(n) | strings to arrays -> sorting -> comparing |
| ArrayValidAnagram (counting version) | O(n) | O(1) | array is always 26 boxes |
| isPalindrome (cleaning version) | O(n) | O(n) | clean the input , before checking |
| isPalindromeSecond (skipping pointers) | O(n) | O(1) | two pointers, but let them skip junk characters as they move |
| Best Time to Buy and Sell Stock | O(n) | O(1) | One loop.Only int variables created |
| Move Zeroes | O(n) | O(1) | insertPos = where the next non-zero goes, then swap |
| Missing Number | O(n) | O(n) | the set is “what I have”, the loop 0..n is “what should be there” |
| Valid Parentheses| O(n) | O(n) | opening = push, closing = check the top and pop |
| Unique | O(n) | O(n) | 2 loops but not nested , HashMap stores up to $n$ unique characters |
|Binary Search | O(log n) | O(1) | O(log n) because it have a loop but he divide the steps, time grow slower , when input grow, if we have 1000 numbers its about 10 steps if we have 1 000 000 its about 20 steps |
|Single Number (HashMap) | O(n) | O(n) | We create a HashMap where each key is a number and its value is the number of times it appears, then return the key whose value is 1 |
| IntersectionOfTwoArrays | O(n + m) | O(n + m) | T: O(n + m) — We traverse both input arrays 
S: O(n) — Because we use nums1 array in the set |
| MajorityElement | O(n) | O(n) | two loops but not nested , hashMap grows with the input |
| RansomNote | O(n+m) | O(k) | k = different letters , the memory depends on the number of distinct letters, not on the length of the string |
| FirstUniqueCharacter | O(n) | O(k) | the second loop we use string and not the map so we can guarantee the order | 
| ReverseString | O(n) | O(1) | O(n) because  loop make n/2 steps |
| MergeSortedArray | O(n) | O(1) | Space:O(1) because we don't have any variable growing with the input  |
| SortedSquares | O(n) | O(n) | Space: O(n) because we made an array which grows with the input |
| ContainsDuplicateII | O(n) | O(n) | Space:O(n) because we made an HashMap which grows with the input array |
| FizzBuzz | O(n) | O(n) | Time:loop iterates n-times Space:ArrayList grows with input | 
| RemoveElement | O(n) | O(1) | Time:loop iterates n-times Space:no variable growing with the input | 

# Mistakes 
| Task | Bug | Fix |
|---------|--------|--------|
|Best Time to Buy and Sell Stock | maxProfit was replaced by the last profit each time. The last profit is not always the biggest |  Math.max(maxProfit, newProfit). Then the best value never goes down |
|MajorityElement | counter++ | counter+=1 or counter+1 |