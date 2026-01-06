import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Main {
  public static WordLadder1 wordLadder1 = new WordLadder1();

  public static void main(String[] args) {

    System.out.println("Hello world!");
    String beginWord = "hit";
    String endWord = "cog";
    List<String> wordList = new ArrayList<>(List.of("hot", "dot", "dog", "lot", "log", "cog"));
    int result = wordLadder1.ladderLength(beginWord, endWord, wordList);
    System.out.println(result);
  }
}