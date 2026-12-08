class BST {
    private Node root;

    // Pre: none. Post: creates an empty tree.
    public BST()
    {
         root = null;
    }

    // Pre: root is a valid BST or null. Post: sets the root.
    public BST(Node root) {
        this.root = root;
    }

    // Pre: none. Post: inserts key if it is not already in the tree.
    void insert(int key){
        if (root == null) root = new Node(key);
        else insertHelper(key, root);
    }

    // Pre: r is not null. Post: inserts key into the subtree if absent.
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

    // Pre: none. Post: returns true if key is in the tree.
    boolean search(int key){
        return searchHelper(key, root);
    }

    // Pre: r is a subtree or null. Post: returns whether key is in it.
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

    // Pre: none. Post: removes and returns key, or returns -1 if absent.
    int remove(int key){
        if (search(key)){
            root = removeHelper(key, root);
            return key;
        }
        return -1;
    }

    // Pre: r is not null. Post: returns the rightmost node in r.
    private Node deleteMain(Node r){
        if (r.right == null) return r;
        else return deleteMain(r.right);
    }

    // Pre: r is a subtree or null. Post: returns its root after removal.
    private Node removeHelper(int key, Node r) {
        if (r == null) return null;
        if (r.key > key){
            r.left = removeHelper(key, r.left);
        }
        else if (r.key < key){
            r.right = removeHelper(key, r.right);
        }
        else {
            if (r.left == null) return r.right;
            if (r.right == null) return r.left;
            Node nDaOne = deleteMain(r.left);
            r.key = nDaOne.key;
            r.left = removeHelper(nDaOne.key, r.left);
        }
        return r;
    }

    // Pre: none. Post: returns the tree with each level on a separate line.
    public String toString(){
        String ans = "";
        for (int i = 0; i < height(root); i++){
            if (i > 0) ans += "\n";
            ans += level(root, i).trim();
        }
        return ans;
    }

    // Pre: r is a subtree or null. Post: returns its height in levels.
    private int height(Node r){
        if (r == null) return 0;
        return 1 + Math.max(height(r.left), height(r.right));
    }

    // Pre: i >= 0. Post: returns keys at level i from left to right.
    private String level(Node r, int i){
        if (r == null) return "";
        if (i == 0) return r.key + " ";
        return level(r.left, i - 1) + level(r.right, i - 1);
    }

    // Pre: none. Post: tests insertion, search, removal and printing.
    public static void main (String[] args){
        BST tree = new BST();
        tree.insert(100);
        tree.insert(7);
        tree.insert(50);
        tree.insert(70);
        tree.insert(60);
        tree.insert(110);
        tree.insert(100);
        System.out.println(tree);
        System.out.println(tree.search(60));
        System.out.println(tree.search(99));
        tree.remove(110);
        tree.remove(7);
        tree.insert(110);
        tree.remove(100);
        System.out.println(tree);
        System.out.println(tree.remove(99));
    }
}
