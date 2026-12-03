class BST {
    private Node root;
    public BST()
    {
         root = null;
    }
    public BST(Node root) {
        this.root = root;
    }
    void insert(int key){
        if (root == null) root = new Node(key);
        else insertHelper(key, root);
    }
    private void insertHelper(int key, Node r) {
        if (r.key > key){
            if (r.left == null) r.left = new Node(key);
            else insertHelper(key, r.left);
        }
        else if (r.key < key) {
            if (r.right == null) r.right = new Node(key);
            else insertHelper(key, r.right);
        }
    }
    boolean search(int key){
        return searchHelper(key, root);
    }
    private boolean searchHelper(int key, Node r) {
        if (r == null) return false;
        boolean ans = false;
        if (r.key == key) ans = true;
        else if (r.key > key){
            if (r.left == null) ans = false;
            else ans = searchHelper(key, r.left);
        }
        else if (r.key < key) {
            if (r.right == null) return false;
            else ans = searchHelper(key, r.right);
        }
        return ans;
    }

    int remove(int key){
        //TO DO
    }
    public String toString(){
        String ans = "";
        for (int i = 0; i < height(root); i++){
            if (i > 0) ans += "\n";
            ans += level(root, i).trim();
        }
        return ans;
    }
    private int height(Node r){
        if (r == null) return 0;
        return 1 + Math.max(height(r.left), height(r.right));
    }
    private String level(Node r, int i){
        if (r == null) return "";
        if (i == 0) return r.key + " ";
        return level(r.left, i - 1) + level(r.right, i - 1);
    }
    public static void main (String[] args){
        // ADD STUFF HERE
    }
}
