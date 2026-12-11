/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

class Solution {
public:
    Node* cloneGraph(Node* node) {
        unordered_map<int, Node*> nodes;
        if (node == nullptr) {
            return nullptr;
        }
        return dfs(nodes, node);
    }
    
    Node* dfs(unordered_map<int, Node*>& nodes, Node* current) {
        nodes[current->val] = new Node(current->val);
        cout << current->val << endl;
        
        for (Node* neighbor : current->neighbors) {
            if (!nodes.contains(neighbor->val)) {
                dfs(nodes, neighbor);
            }
        }
        vector<Node*> deepCopyNeighbors = nodes[current->val]->neighbors;
        for (Node* vertices : current->neighbors) {
            int vertVal = vertices->val;
            //all nodes should be explored by then so no check
            Node* existingCopy = nodes[vertVal];
            deepCopyNeighbors.push_back(existingCopy);
        }
        
        nodes[current->val]->neighbors = deepCopyNeighbors;
        return nodes[current->val];
    }
    
    //we'll need:
    //val -> node*
    //val -> {adjacent}
    //dfs
    //return vector<Node*>  with val and empty neighbor
    //val->neighbor are recorded to unordered_map
    //
    
    //helper
    //traverse graph with the node we're given
    //at the same time we need to create the graph based on
    //what we learn from the nodes we visit
    
    //dfs
    //track visited nodes
    //we'll need a set because we dont know all the nodes
    //instead a set we';l need a unordered_map
    //because
    //we haven't created nodes yet so it'll be value->Node*
    //and if we visit a node we should create one.
    //need to make a deep copy of neighbors
    //values need to be copied
    
    
    // visited set<Node>
        
        // helper(original node, new node)
        // for every neighbor in node's neighbors:
        //  add helper(neighbor) to new node's neighbor list
        // 
        // return new node
};