// Question: https://leetcode.com/problems/smallest-string-with-swaps/description/

class SmallestStringWithSwaps {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        char[] letters = s.toCharArray();
        int level = 0;
        int n = letters.length;
        List<Integer>[] graph = new ArrayList[n];
        boolean[] isIndexVisited = new boolean[n];
        boolean isTest = false;

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        for (List<Integer> pair: pairs) {
            int first = pair.get(0);
            int second = pair.get(1);
            graph[first].add(second);
            graph[second].add(first);
        }
        if (isTest) {
            System.out.println("s: " + s + "\n\npairs: ");
            for (List<Integer> pair: pairs) {
                System.out.println(" * " + pair);
            }
            System.out.println("\ngraph:");
            for (int i = 0; i < graph.length; i++) {
                System.out.println(" * " + i + ": " + graph[i]);
            }
            System.out.print("-------------------------------------------------------");
        }

        for (int i = 0; i < n; i++) {
            if (isIndexVisited[i]) {
                continue;
            }

            Queue<Integer> queue = new LinkedList<>();
            List<Character> chars = new ArrayList<>();
            List<Integer> indices = new ArrayList<>();

            isIndexVisited[i] = true;
            queue.offer(i);

            while (!queue.isEmpty()) {
                if (isTest) {
                    System.out.println("\nlevel " + level + " | queue: " + queue);
                }

                int size = queue.size();

                while (size-- > 0) {
                    int top = queue.poll();
                    chars.add(letters[top]);
                    isIndexVisited[top] = true;
                    indices.add(top);

                    for (int next: graph[top]) {
                        if (!isIndexVisited[next]) {
                            isIndexVisited[next] = true;
                            queue.offer(next);
                        }
                    }
                }

                level++;
            }
            if (isTest) {
                System.out.println(" * before sort | chars: " + chars + " | indices: " + indices);
            }

            Collections.sort(chars);
            Collections.sort(indices);
            if (isTest) {
                System.out.println(" * after sort  | chars: " + chars + " | indices: " + indices);
            }

            for (int j = 0; j < indices.size(); j++) {
                letters[indices.get(j)] = chars.get(j);
            }
        }
        if (isTest) {
            System.out.println("-------------------------------------------------------\nresult: " + Arrays.toString(letters));
        }

        return new String(letters);
    }
}
