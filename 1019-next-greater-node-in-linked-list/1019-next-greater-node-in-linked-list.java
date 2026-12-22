/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ListNode curr = head;
        Deque<int[]> st = new ArrayDeque<>();

        int n = 0;
        while(curr != null){
            n++;
            curr = curr.next;
        }
        int[] ans = new int[n];

        curr = head;
        n = 0;
        while(curr != null){
            while(!st.isEmpty() && (st.peek()[0] < curr.val)){
                int[] temp = st.pop();
                int idx = temp[1];
                ans[idx] = curr.val;
            }

            st.push(new int[]{curr.val, n});
            curr = curr.next;
            n++;
        }
        return ans;
    }
}