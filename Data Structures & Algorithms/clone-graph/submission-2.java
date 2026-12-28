/*
## LeetCode 133 – Clone Graph

### Approach: DFS + HashMap

Use a `HashMap<Node, Node>` to maintain the mapping between each original node and its cloned node.

**Algorithm:**
1. Handle null input by returning `null`.
2. Check whether the original node already exists in the HashMap. If yes, return its clone.
3. Otherwise, create a new node with the same value.
4. Store the original node and its clone in the HashMap **before traversing neighbours**.
5. Recursively clone each neighbour and add it to the cloned node's neighbour list.
6. Return the cloned node.

### Why HashMap?

Graphs can contain cycles. For example, Node 1 may connect to Node 2, which eventually connects back to Node 1.

The HashMap prevents infinite recursion by allowing us to reuse an already-created clone.

### Complexity Analysis

- **Time Complexity:** O(V + E) — each vertex and edge is processed.
- **Space Complexity:** O(V) — HashMap and recursion stack.

### Key Learning

Always store the cloned node in the HashMap **before** recursively exploring its neighbours. This is essential for handling cycles in graphs.

**Pattern:** DFS + HashMap (Original Node → Cloned Node).
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    HashMap<Node,Node> map;
    public Node cloneGraph(Node node) {
        map = new HashMap<>();
        return dfs(node);
    }
    public Node dfs(Node node)
    {
        if(map.containsKey(node))
        {
            return map.get(node);
        }
        if(node==null)
                return null;
        Node clone = new Node(node.val);
        map.put(node,clone);
        ArrayList<Node> neighbors = new ArrayList<>();
        for(Node neighbor: node.neighbors){
            neighbors.add(dfs(neighbor));
        }
        clone.neighbors = neighbors;
        return clone;

    }
}