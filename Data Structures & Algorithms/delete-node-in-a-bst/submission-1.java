
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return root;
        }

        if (key < root.val){
           root.left =  deleteNode(root.left,key);
        }else if(key > root.val){
           root.right =  deleteNode(root.right,key);
        }else{
            if(root.left != null && root.right != null){
                TreeNode temp = root.right;
                while(temp.left != null){
                    temp = temp.left;
                }
                int lmax = temp.val;
                root.val = lmax;
                root.right = deleteNode(root.right, lmax);
                return root;
            }else if (root.left != null){
                return root.left;
            }else if( root.right != null){
                return root.right;
            }else{
                return null;
            }
        }
        return root;
    }
}