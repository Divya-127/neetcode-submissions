/*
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
        if(node!=null){
        Node clone = new Node(node.val);
        map.put(node,clone);
        ArrayList<Node> neighbors = new ArrayList<>();
        for(Node neighbor: node.neighbors){
            neighbors.add(dfs(neighbor));
        }
        clone.neighbors = neighbors;
        return clone;
        }
        return null;
    }
}