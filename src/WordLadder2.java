import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class WordLadder2 {
  Map<String, Integer> visited = new HashMap<>();
  Map<Integer, List<List<String>>> paths = new HashMap<>();
  int minSize = Integer.MAX_VALUE;
  public void dfs(String endWord, List<String> path, Map<String, List<String>> dictList) {
    int len = path.size();
    String word = path.get(len - 1);

    if(word.equals(endWord)) {
      List<List<String>> newPath = paths.getOrDefault(len, new ArrayList<>());
      newPath.add(new ArrayList<>(path));
      paths.put(len, newPath);
      minSize = Math.min(minSize, len);
      return;
    }
    if(len >= minSize) return;

    for(int i = 0; i < endWord.length(); i++) {
      String newWord = word.substring(0, i) + "*" + word.substring(i + 1);
      List<String> adjacentWords = dictList.getOrDefault(newWord, new ArrayList<>());
      adjacentWords.forEach(adjacentWord -> {
        if(!visited.contains(adjacentWord)) {
          visited.add(adjacentWord);
          List<String> possiblity = new ArrayList<>();
          possiblity.addAll(path);
          possiblity.add(adjacentWord);

          dfs(endWord, possiblity, dictList);
          visited.remove(adjacentWord);
        }
      });
    }

  }

  public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
    int n = beginWord.length();

    Map<String, List<String>> dictList = new HashMap<>();
    wordList.forEach(word -> {
      for(int i = 0; i < n; i++) {
        String newWord = word.substring(0, i) + "*" + word.substring(i + 1);
        dictList.computeIfAbsent(newWord, k -> new ArrayList<>()).add(word);
      }
    });

    Queue<Pair<String, Integer>> bfs = new LinkedList<>();
    bfs.add(new Pair<>(beginWord, 1));
    visited.put(beginWord, 1);





    dfs(endWord, path, dictList);
    return paths.getOrDefault(minSize, new ArrayList<>());
  }
}
