/**
 * A singly linked list implementation with head and tail pointers.
 *
 * <p>This class maintains:
 * <ul>
 *   <li>{@code head} – reference to the first node in the list</li>
 *   <li>{@code tail} – reference to the last node (used for O(1) appends)</li>
 *   <li>{@code size} – number of nodes currently in the list</li>
 * </ul>
 *
 * <p>Invariant: if the list is empty, both {@code head} and {@code tail} are
 * {@code null}; otherwise {@code head} points to the first node, {@code tail}
 * points to the last node, and {@code size >= 1}.
 *
 * @author vijayhiremath01
 * @see Node
 */
public class LL {

    /** Reference to the first node; {@code null} when the list is empty. */
    private Node head ;

    /** Reference to the last node; {@code null} when the list is empty. */
    private Node tail ;

    /** Number of nodes currently stored in the list. */
    private int size ;

    /**
     * Creates an empty linked list.
     * Both {@code head} and {@code tail} start as {@code null}.
     */
    public LL(){
        this.size = 0 ;
    }

    /**
     * Inserts a new node containing {@code val} at the beginning of the list.
     *
     * <p>Algorithm:
     * <ol>
     *   <li>Create a new node with the given value.</li>
     *   <li>Point the new node's {@code next} to the current {@code head}.</li>
     *   <li>Move {@code head} to the new node.</li>
     *   <li>If the list was empty ({@code tail == null}), set {@code tail}
     *       to the new node as well.</li>
     *   <li>Increment {@code size}.</li>
     * </ol>
     *
     * <p>Time complexity: O(1).
     *
     * @param val the value to insert
     */
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head ;
        head = node ;

        // Only fires on the very first insert: list was empty,
        // so head and tail must point to the same (only) node.
        if(tail == null){
            tail = head ;
        }

        size += 1 ;
    }

    /**
     * Inserts a new node containing {@code val} at the end of the list.
     *
     * <p>If the list is empty, this delegates to {@link #insertFirst(int)}
     * because a single-node list has {@code head == tail}.
     * Otherwise, the new node is linked after {@code tail} and {@code tail}
     * is advanced to it.
     *
     * <p>Time complexity: O(1) thanks to the {@code tail} pointer.
     *
     * @param val the value to insert
     */
    public void insertLast(int val){
        // Empty list → insertFirst handles head/tail correctly.
        if(tail == null){
            insertFirst(val);
            return ;
        }

        Node node = new Node(val);
        tail.next = node ;   // old tail now points to the new node
        tail = node ;        // advance tail to the new last node

        size++ ;
    }

    public void insertRandom(int val , int index){
        if(index == 0){
            insertFirst(val);
            return; 
        }

        if(index == size){
            insertLast(val);
            return;
        }

        Node temp = head ; 
        for(int i = 1 ; i < index ; i++){
            temp = temp.next ;
        }

        Node node = new Node(val , temp.next);
        temp.next = node ; 

        size++ ; 
    }

    public int deleteFirst(){
        int val = head.value ;
        head = head.next ;

        if(head == null){
            tail = null ; 
        } 
        size-- ; 
        return val ;
    }

    public Node get(int index){
        Node temp = head ; 
        for(int i = 0 ; i < index; i++){
            temp = temp.next ; 
        }

        return temp ; 
    }

    public int deleteLast(){
        if(size <= 1){
            return deleteFirst();
        }

        Node secondLast = get(size - 2);
        int val = tail.value ; 
        tail = secondLast ; 
        tail.next = null ; 

        size-- ; 
        return val ;
    }

    /**
     * Deleting the random value from the linked list
     */
    public int deleteRandom(int index){
        if(index == 0){
            return deleteFirst();
        }

        if(index == size - 1){
            return deleteLast();
        }
    
        Node prev = get(index - 1);
        int val = prev.next.value ; 
        prev.next = prev.next.next ; 
        size-- ; 

        return val ; 
    } 

    /**
     * Prints the entire list in the form {@code v1 -> v2 -> ... -> null}.
     *
     * <p>Walks the list with a temporary pointer so that {@code head} and
     * {@code tail} are never disturbed. Ends the line with {@code "null"}
     * to visually mark the end of the chain.
     *
     * <p>Time complexity: O(n).
     */
    public void display(){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next ;
        }
        System.out.println("null");
    }

    /**
     * Internal node representation for the linked list.
     *
     * <p>Each node stores an integer value and a reference to the next node.
     * Being a {@code private} inner class, it is not visible outside
     * {@code LL}, keeping the internal structure fully encapsulated.
     *
     * @author vijayhiremath01
     */
    private class Node {

        /** The integer payload stored in this node. */
        private int value ;

        /** Reference to the next node; {@code null} means end of list. */
        private Node next ;

        /**
         * Creates a node with the given value and {@code next = null}.
         *
         * @param value the payload for this node
         */
        public Node(int value){
            this.value = value ;
        }

        /**
         * Creates a node with the given value and explicit next pointer.
         * Useful when splicing a node between two existing nodes.
         *
         * @param value the payload for this node
         * @param next  the node this one should point to
         */
        public Node(int value , Node next){
            this.value = value ;
            this.next = next ;
        }

    }

}