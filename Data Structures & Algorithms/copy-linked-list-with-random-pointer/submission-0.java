class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        // Step 1: Clone nodes add
        Node temp = head;

        while (temp != null) {
            Node cloneNode = new Node(temp.val);

            cloneNode.next = temp.next;
            temp.next = cloneNode;

            temp = cloneNode.next;
        }

        // Step 2: Copy random pointers
        temp = head;

        while (temp != null) {
            Node oldNode = temp;
            Node newNode = temp.next;

            // Observation: newNode's random =
            // oldNode's random's next
            if (oldNode.random != null) {
                newNode.random = oldNode.random.next;
            }

            // Move temp ahead
            temp = newNode.next;
        }

        // Step 3: Detach the list
        temp = head;
        Node ansListHead = head.next;

        while (temp != null) {
            Node oldNode = temp;
            Node cloneNode = temp.next;

            // Detach logic
            oldNode.next = cloneNode.next;

            if (cloneNode.next != null) {
                cloneNode.next = cloneNode.next.next;
            }

            // Move temp forward
            temp = temp.next;
        }

        return ansListHead;
    }
}