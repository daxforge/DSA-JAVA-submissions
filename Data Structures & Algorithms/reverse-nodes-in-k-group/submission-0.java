class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        //check length of LL and act accordingly
        int len = 0;
        ListNode temp = head;
        while(temp != null){
            len++;
            temp = temp.next;
        }
        if(len<k){
            return head;

        }
        //first k len group ka reverse krna h
        ListNode prev = null;
        ListNode curr = head;

        for(int i =1;i<=k;i++){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;

        }
        //remaining list ko recursion se solve karwalo
        ListNode recursionKAnsKaHead = reverseKGroup(curr,k);
        //join both list
        head.next = recursionKAnsKaHead;
        //LL is reversed as per ques demand
        return prev;
        
    }
}