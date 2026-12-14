import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

/**
 * All 20 Stream API string problems, each as a method you can call with the
 * example inputs from the problem statements. Assumes Java 17+ (.toList(), records).
 * Try each one yourself before reading the answer.
 */
public class StreamStringProblems {

    // ===================== BEGINNER =====================

    // 1. Count the vowels in a string
    // Input: "Hello World Java"  ->  Output: 5
    static long countVowels(String s) {
        return s.toLowerCase().chars()
                .filter(c -> "aeiou".indexOf(c) >= 0)
                .count();
    }

    // 2. Convert every word to uppercase and join with a space
    // Input: "java stream api"  ->  Output: "JAVA STREAM API"
    static String upperWords(String s) {
        return Arrays.stream(s.split("\\s+"))
                .map(String::toUpperCase)
                .collect(Collectors.joining(" "));
    }

    // 3. Remove duplicate characters, preserving order
    // Input: "programming"  ->  Output: "progamin"
    static String removeDuplicates(String s) {
        return s.chars().distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    // 4. Check if a string is a palindrome (case-sensitive)
    // Input: "madam" -> true, "hello" -> false
    static boolean isPalindrome(String s) {
        return IntStream.range(0, s.length() / 2)
                .allMatch(i -> s.charAt(i) == s.charAt(s.length() - 1 - i));
    }

    // 5. Reverse each word in a sentence
    // Input: "java is fun"  ->  Output: "avaj si nuf"
    static String reverseEachWord(String s) {
        return Arrays.stream(s.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));
    }

    // 6. Character frequency map
    // Input: "banana"  ->  Output: {a=3, b=1, n=2}
    static Map<Character, Long> charFrequency(String s) {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    // ===================== INTERMEDIATE =====================

    // 7. First non-repeating character
    // Input: "swiss"  ->  Output: Optional[w]
    // LinkedHashMap keeps insertion order, so "first" really means first.
    static Optional<Character> firstNonRepeating(String s) {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    // 8. Anagram check
    // "listen","silent" -> true ; "hello","world" -> false
    static boolean isAnagram(String a, String b) {
        return sortedChars(a).equals(sortedChars(b));
    }

    private static String sortedChars(String s) {
        return s.chars().sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    // 9. Longest word
    // Input: "I love Java streams"  ->  Output: Optional[streams]
    // On a tie, max() keeps the first word it saw.
    static Optional<String> longestWord(String s) {
        return Arrays.stream(s.split("\\s+"))
                .max(Comparator.comparingInt(String::length));
    }

    // 10. Capitalize the first letter of each word
    // Input: "hELLO wORLD from jAVA"  ->  Output: "Hello World From Java"
    static String capitalizeWords(String s) {
        return Arrays.stream(s.split("\\s+"))
                .filter(w -> !w.isEmpty())
                .map(w -> w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }

    // 11. Second longest distinct word
    // Input: "I love java streams and lambda"  ->  Output: Optional[lambda]
    // If two words tie for longest, skip(1) returns the other one - clarify tie handling.
    static Optional<String> secondLongestWord(String s) {
        return Arrays.stream(s.split("\\s+"))
                .distinct()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst();
    }

    // ===================== ADVANCED =====================

    // 12. Top 3 most frequent words (ties broken alphabetically)
    // Input: "java is great and java is fun and java is powerful"  ->  [is, java, and]
    static List<String> top3Words(String s) {
        return Arrays.stream(s.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }

    // 13. Group anagrams
    // Input: ["eat","tea","tan","ate","nat","bat"]  ->  [[eat, tea, ate], [tan, nat], [bat]]
    // Group order can vary because the underlying map is a HashMap.
    static Collection<List<String>> groupAnagrams(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(StreamStringProblems::sortedChars))
                .values();
    }

    // 14. Group by length (TreeMap, uppercase values)
    // Input: ["java","is","fun","and","stream"]  ->  {2=[IS], 3=[FUN, AND], 4=[JAVA], 6=[STREAM]}
    static Map<Integer, List<String>> groupByLength(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(
                        String::length,
                        TreeMap::new,
                        Collectors.mapping(String::toUpperCase, Collectors.toList())));
    }

    // 15. Palindromes vs non-palindromes
    // Input: ["madam","java","level","stream","noon"]
    // Output: {false=[java, stream], true=[madam, level, noon]}
    static Map<Boolean, List<String>> partitionPalindromes(List<String> words) {
        return words.stream()
                .collect(Collectors.partitioningBy(
                        w -> new StringBuilder(w).reverse().toString().equals(w)));
    }

    // 16. Run-length encoding
    // Input: "aaabbc"  ->  Output: "a3b2c1"
    // The regex splits between two different neighbouring characters, so each
    // piece is one run. This stays correct for "aabaa" -> "a2b1a2"
    // (a groupingBy-count version would wrongly give "a4b1").
    static String runLengthEncode(String s) {
        if (s.isEmpty()) return "";
        return Arrays.stream(s.split("(?<=(.))(?!\\1)"))
                .map(run -> run.charAt(0) + "" + run.length())
                .collect(Collectors.joining());
    }

    // 17. Unique characters across words, sorted
    // Input: ["java","stream"]  ->  Output: [a, e, j, m, r, s, t, v]
    static List<Character> uniqueSortedChars(List<String> words) {
        return words.stream()
                .flatMapToInt(String::chars)
                .distinct()
                .sorted()
                .mapToObj(c -> (char) c)
                .toList();
    }

    // 18. Shortest and longest word with teeing
    // Input: ["java","is","stream","fun"]  ->  MinMax[min=is, max=stream]
    record MinMax(String min, String max) {}

    static MinMax shortestAndLongest(List<String> words) {
        return words.stream().collect(Collectors.teeing(
                Collectors.minBy(Comparator.comparingInt(String::length)),
                Collectors.maxBy(Comparator.comparingInt(String::length)),
                (min, max) -> new MinMax(min.orElse(null), max.orElse(null))));
    }

    // 19. Most frequent character per word
    // Input: ["banana","hello","java"]  ->  {banana=a, hello=l, java=a}
    // If a word has a tie (like "abab"), max() picks one arbitrarily - ask how ties should work.
    static Map<String, Character> mostFrequentCharPerWord(List<String> words) {
        return words.stream().distinct().collect(Collectors.toMap(
                Function.identity(),
                w -> w.chars().mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .get().getKey()));
    }

    // 20. First letter -> comma-joined words
    // Input: ["apple","avocado","banana","blueberry","cherry"]
    // Output: {a=apple,avocado, b=banana,blueberry, c=cherry}
    // Without the merge function (a, b) -> a + "," + b this throws IllegalStateException: Duplicate key.
    static Map<Character, String> joinByFirstLetter(List<String> words) {
        return words.stream()
                .collect(Collectors.toMap(
                        w -> w.charAt(0),
                        Function.identity(),
                        (a, b) -> a + "," + b));
    }

    // ===================== RUN ALL =====================

    public static void main(String[] args) {
        System.out.println("1.  " + countVowels("Hello World Java"));
        System.out.println("2.  " + upperWords("java stream api"));
        System.out.println("3.  " + removeDuplicates("programming"));
        System.out.println("4.  " + isPalindrome("madam") + ", " + isPalindrome("hello"));
        System.out.println("5.  " + reverseEachWord("java is fun"));
        System.out.println("6.  " + charFrequency("banana"));
        System.out.println("7.  " + firstNonRepeating("swiss"));
        System.out.println("8.  " + isAnagram("listen", "silent") + ", " + isAnagram("hello", "world"));
        System.out.println("9.  " + longestWord("I love Java streams"));
        System.out.println("10. " + capitalizeWords("hELLO wORLD from jAVA"));
        System.out.println("11. " + secondLongestWord("I love java streams and lambda"));
        System.out.println("12. " + top3Words("java is great and java is fun and java is powerful"));
        System.out.println("13. " + groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
        System.out.println("14. " + groupByLength(List.of("java", "is", "fun", "and", "stream")));
        System.out.println("15. " + partitionPalindromes(List.of("madam", "java", "level", "stream", "noon")));
        System.out.println("16. " + runLengthEncode("aaabbc") + "  (and aabaa -> " + runLengthEncode("aabaa") + ")");
        System.out.println("17. " + uniqueSortedChars(List.of("java", "stream")));
        System.out.println("18. " + shortestAndLongest(List.of("java", "is", "stream", "fun")));
        System.out.println("19. " + mostFrequentCharPerWord(List.of("banana", "hello", "java")));
        System.out.println("20. " + joinByFirstLetter(List.of("apple", "avocado", "banana", "blueberry", "cherry")));
    }
}