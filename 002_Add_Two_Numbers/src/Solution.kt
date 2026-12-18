class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var dummy = ListNode(0)    // contains the reference to the list entry node
        var tail = dummy
        var ref1 = l1
        var ref2 = l2
        var carry = 0
        while (ref1 != null || ref2 != null || carry != 0) {
            // do math
            var sum = (ref1?.`val` ?: 0) + (ref2?.`val` ?: 0) + carry
            carry = sum / 10
            // do list
            tail.next = ListNode(sum % 10)
            tail = tail.next!!
            // next step
            ref1 = ref1?.next
            ref2 = ref2?.next
        }
        return dummy.next
    }
}