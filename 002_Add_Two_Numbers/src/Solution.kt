class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var resultList: ListNode? = null    // contains the reference to the list entry node
        var resultTail: ListNode? = null    // the head of a number
        var ref1 = l1
        var ref2 = l2
        var carry = 0
        while (ref1 != null || ref2 != null || carry != 0) {
            // do math
            var sum = (ref1?.`val` ?: 0) + (ref2?.`val` ?: 0) + carry
            carry = sum / 10
            // do list
            val tmpNode = ListNode(sum % 10)
            if (resultList == null) {
                resultList = tmpNode
                resultTail = resultList
            }
            else {
                resultTail!!.next = tmpNode
                resultTail = tmpNode
            }
            // next step
            ref1 = ref1?.next
            ref2 = ref2?.next
        }
        return resultList
    }
}