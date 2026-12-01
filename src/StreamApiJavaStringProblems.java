import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamApiJavaStringProblems {
    //Solutions assume Java 17+ (.toList()). Try each one yourself before reading the answer.

    String s = "StreamApiStringProblems";


    //Beginner

    //1. Count the vowels in a string
    //Input: "Hello World Java"
    //Output: 5 (e, o, o, a, a)
    long count = s.toLowerCase().chars()
            .filter(c -> "aeiou".indexOf(c) >= 0)
            .count();

    //2. Convert every word to uppercase and join with a space
    //Input: "java stream api"
    //Output: "JAVA STREAM API"
    String result = Arrays.stream(s.split("\\s+"))
            .map(String::toUpperCase)
            .collect(Collectors.joining(" "));

    //3. Remove duplicate characters, preserving order
    String result1 = s.chars().distinct()
            .mapToObj(c -> String.valueOf((char) c))
            .collect(Collectors.joining());

    //4. Check if a string is a palindrome
    boolean isPal = IntStream.range(0, s.length() / 2)
            .allMatch(i -> s.charAt(i) == s.charAt(s.length() - 1 - i));

    //5. Reverse each word in a sentence
    String result3 = Arrays.stream(s.split(" "))
            .map(w -> new StringBuilder(w).reverse().toString())
            .collect(Collectors.joining(" "));


}