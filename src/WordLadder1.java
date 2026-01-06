import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class WordLadder1 {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
      int len = beginWord.length();
      Map<String, List<String>> dict = new HashMap<>();
      wordList.forEach(word -> {
        for (int j = 0; j < len; j++) {
          String regex = word.substring(0, j) + "*" + word.substring(j + 1);
          dict.computeIfAbsent(regex, k -> new ArrayList<>()).add(word);
        }
      });

      Queue<Pair<String, Integer>> bfs = new LinkedList<>();
      bfs.add(new Pair<>(beginWord, 1));

      Set<String> visited = new HashSet<>();
      visited.add(beginWord);

      while(!bfs.isEmpty()) {
        Pair<String, Integer> node = bfs.remove();
        String word = node.getKey();
        int level = node.getValue();

        for(int i = 0; i < len; i++) {
          String regex = word.substring(0, i) + "*" + word.substring(i + 1);
          List<String> adjacentWords = dict.getOrDefault(regex, new ArrayList<>());
          for (String adjacentWord : adjacentWords) {
            if (adjacentWord.equals(endWord)) {
              return level + 1;
            }
            if (!visited.contains(adjacentWord)) {
              visited.add(adjacentWord);
              bfs.add(new Pair(adjacentWord, level + 1));
            }
          }
        }
      }
      return 0;
    }
}
