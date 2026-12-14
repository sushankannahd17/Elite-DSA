/* Structure for tree and linked list
class Node {
  public int data;
  public Node left, right;

  public Node(int x) {
      data = x;
      left = right = null;
  }
};*/
class Solution {
    public Node treeToDLL(Node root) {
        // code here
        List<Integer> ans=new ArrayList<>();
        helper(root, ans);
        
        Node head=null, tail=null;
        for (int val : ans) {
            Node newNode=new Node(val);
            
            if (head==null) {
                head=tail=newNode;
            } else {
                tail.right=newNode;
                newNode.left=tail;
                tail=newNode;
            }
        }
        
        return head;
    }
    
    private void helper(Node root, List<Integer> ans) {
        if (root==null) return;
        helper(root.left, ans);
        ans.add(root.data);
        helper(root.right, ans);
    }
};