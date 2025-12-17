import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

/**
 * Class to implement a binary search tree data structure using linked nodes
 */
public class TreeSet<E> implements Cloneable{
    // data members
    private TreeNode root;
    private int size;
    private Comparator<E> comparator;
    // Inner class for the tree nodes
    private class TreeNode{
        E value;
        TreeNode left, right;
        TreeNode(E val){
            value = val;
            left = right = null;
        }
    }
    /**
     * private method to compare two E values using natural ordering or the comparator object
     * @param value1 the first value
     * @param value2 the second value
     * @return 0   if value1 and value2 are equal
     *         > 0 if value1 is after value2
     *         < 0 if value1 is before value2
     */
    private int compare(E value1, E value2){
        if(comparator == null){
            return ((Comparable) value1).compareTo(value2);
        }
        else{
            return comparator.compare(value1, value2);
        }
    }
    /**
     * Default constructor
     * Create an empty binary search tree
     */
    public TreeSet(){
        root = null;
        size = 0;
        comparator = null;
    }
    /**
     * Constructor with a comparator
     * Create an empty binary search tree
     */
    public TreeSet(Comparator<E> c){
        root = null;
        size = 0;
        comparator = c;
    }
    /**
     * Getter of the size of the tree
     * @return the number of nodes in the tree
     */
    public int size(){
        return size;
    }
    /**
     * @return true if the tree is empty, false otherwise
     */
    public boolean isEmpty(){
        return (size == 0);
    }
    /**
     * clears the tree
     */
    public void clear(){
        root = null;
        size = 0;
    }
    /**
     * Search method
     * @param element the value being looked up
     * @return true if element is found in the tree, false otherwise
     */
    public boolean contains(E element){
        if (root == null){
            return false;
        }
        TreeNode current = root;
        while(current != null){
            int c = compare(element,current.value);
            if(c == 0)
                return true;
            else if(c < 0)
                current = current.left;
            else
                current = current.right;
        }
        return false;   
    }
    /**
     * Ading a new element to the tree
     * @param element the value to add in the tree
     * @return true if element was added succesfully, false if element already exists in the tree
     */
    public boolean add(E element){
        TreeNode newNode = new TreeNode(element);
        if (root == null){
            root = newNode;
        }
        else{
            TreeNode current = root, parent = null;
            while(current != null){
                parent = current;
                int c = compare(element, current.value);
                if(c == 0)
                    return false;
                else if(c < 0)
                    current = current.left;
                else
                    current = current.right;
            }
            if(compare(element,parent.value) < 0)
                parent.left = newNode;
            else
                parent.right = newNode;
        }
        size++;
        return true;
    }
    /**
     * Removing an element from the tree
     * @param element the value to be removed from the tree
     * @return true if element was found and removed, false if element was not found
     */
    public boolean remove(E element){
        if (root == null){
            return false;
        }
        // First, find the node with value element
        TreeNode node = root, parent = null;
        while(node != null){
            int c = compare(element, node.value);
            if(c == 0){
                break;
            }
            parent = node;
            if(c < 0)
                node = node.left;
            else
                node = node.right;
        }
        if (node == null){
            return false; // value not found
        }
        // case 1: Leaf node
        if(node.left == null && node.right == null){
            if(parent == null){ // the only node in the tree
                root = null; size = 0;
            }
            else{
                if(parent.left == node)
                    parent.left = null;
                else
                    parent.right = null;
            }
        }
        // case 2: node has a right child only
        else if(node.left == null){
            if(parent == null)
                root = node.right;
            else if (parent.left == node)
                parent.left = node.right;
            else   
                parent.right = node.right;
        }
        // case 2: node has a left child only
        else if(node.right == null){
            if(parent == null)
                root = node.left;
            else if(parent.left == node)
                parent.left = node.left;
            else
                parent.right = node.left;
        }
        // case 3: node has two children
        else{
            TreeNode rightMostCurrent = node.left;
            TreeNode rightMostParent = node;
            while(rightMostCurrent.right != null){
                rightMostParent = rightMostCurrent;
                rightMostCurrent = rightMostCurrent.right;
            }
            node.value = rightMostCurrent.value;
            if(rightMostParent.left == rightMostCurrent)
                rightMostParent.left = rightMostCurrent.left;
            else
                rightMostParent.right = rightMostCurrent.left;
        }
        size--;
        return true;
    }
   
    /**
     * Preorder Traversal method
     */
    public void preorder(){
        System.out.print("[");
        preorder(root);
        System.out.println("]");
    }
    /**
     * Preorder Traversal recursive helper method
     * @param node the node where the traversal starts
     */
    public void preorder(TreeNode node){
        if(node != null){
            System.out.print(node.value + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }
    /**
     * Inorder Traversal method
     */
    public void inorder(){
        System.out.print("[");
        inorder(root);
        System.out.println("]");
    }
    /**
     * Inorder Traversal recursive helper method
     * @param node the node where the traversal starts
     */
    public void inorder(TreeNode node){
        if(node != null){
            inorder(node.left);
            System.out.print(node.value + " ");
            inorder(node.right);
        }
    }
    /**
     * Postorder Traversal method
     */
    public void postorder(){
        System.out.print("[");
        postorder(root);
        System.out.println("]");
    }
    /**
     * Postorder Traversal recursive helper method
     * @param node the node where the traversal starts
     */
    public void postorder(TreeNode node){
        if(node != null){
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.value + " ");
        }
    }  
    /**
     * Adds the elements of the collection c to this tree
     * @param c the collection to be added to this tree
     * @return true if the addition was successful
     */
    public boolean addAll(Collection<? extends E> c){
        boolean changed = false; for (E e : c) {
             if (add(e)) changed = true; 
            } 
        return changed;
    }
    /**
     * removes the elements of this tree that are not in the collection c
     * @param c the collection to be compared to this tree
     * @return true if the intersection was successful
     */
    public boolean retainAll(Collection<?> c){
        List<E> toRemove = new ArrayList<>();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            if (!c.contains(e)) {
                toRemove.add(e);
            }
        }
        return removeAll(toRemove);
    }
    /**
     * removes the elements of this tree that are in the collection c
     * @param c the collection to be compared to this tree
     * @return true if the difference was successful
     */
    public boolean removeAll(Collection<?> c){
        boolean changed = false;
        for (Object o : c) {
            @SuppressWarnings("unchecked") E e = (E) o;
            if (remove(e)) changed = true;
        }
        return changed;
    }

    /**
     * first method
     * @return the lowest value in the tree
     */
    public E first(){
        if (root == null) return null;
        TreeNode node = root;
        while (node.left != null) node = node.left;
        return node.value;
    }
    /**
     * last method
     * @return the highest value in the tree
     */
    public E last(){
        if (root == null) return null;
        TreeNode node = root;
        while (node.right != null) node = node.right;
        return node.value;
    }
    /**
     * ceiling method
     * @return the least element in this tree greater than or equal to the given value, or
     *         null if there is no such element
     */
    public E ceiling(E value){
        TreeNode node = root;
        E candidate = null;
        while (node != null) {
            int cmp = comparator.compare(value, node.value);
            if (cmp == 0) return node.value;
            else if (cmp < 0) {
                candidate = node.value;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return candidate;
    }
    /**
     * floor method
     * @return the greatest element in this tree less than or equal to the given value, or 
     *         null if there is no such element
     */
    public E floor(E value){
        TreeNode node = root;
        E candidate = null;
        while (node != null) {
            int cmp = comparator.compare(value, node.value);
            if (cmp == 0) return node.value;
            else if (cmp > 0) {
                candidate = node.value;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return candidate;
    }
    /**
     *   iterator() method
     *   @return iterator object pointing to the first element in the inorder traversal
     */
    public Iterator<E> iterator(){
        return new TreeSetIterator();
    }
    /*******************************************************
     * Inner class to implement the interface Iterator<E>  *
     * (inorder traversal implemented by the iterator)     *
     *******************************************************/
    private class TreeSetIterator implements Iterator<E>{

        private Stack<TreeNode> stack = new Stack<>();

        /**
         * Default constructor
         */
        public TreeSetIterator(){
            stack = new Stack<>();
            pushLeft(root);
        }

        private void pushLeft(TreeNode node){ 
            while (node != null) {
                stack.push(node); node = node.left; 
            } 
        }

        /**
         *    @return true if there is a next element to access in the tree, false otherwise
         */
        public boolean hasNext(){
            return !stack.isEmpty();
        }
        /**
         * @return the value of the current element and moves to the next element
         * @throws ArrayIndexOutOfBoundsException if there is no current element
         */
        public E next(){
            if (!hasNext()) { throw new NoSuchElementException("No more elements in TreeSet"); }
            TreeNode node = stack.pop();
            E result = node.value;
            if (node.right != null) {
                pushLeft(node.right);
            }
            return result;
        }
    }
    /**
     * clone this tree
     * @return a deep copy of this tree
     */
    public Object clone(){
        TreeSet<E> copy = new TreeSet<>(comparator);
        copy.root = cloneRecursive(root);
        copy.size = this.size;
        return copy;
    }

    private TreeNode cloneRecursive(TreeNode node) {
        if (node == null) return null;
        TreeNode newNode = new TreeNode(node.value);
        newNode.left = cloneRecursive(node.left);
        newNode.right = cloneRecursive(node.right);
        return newNode;
    }
}