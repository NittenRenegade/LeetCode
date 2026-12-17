class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var resultList: ListNode? = null    // contains the reference to the list entry node
        var resultHead: ListNode? = null    // contains temporary list tail - the head of a number
        var ref1 = l1
        var ref2 = l2
        var stash: Int = 0
        while (ref1 != null || ref2 != null || stash != 0) {
            // do math
            var singlePlaseSum = (ref1?.`val` ?: 0) + (ref2?.`val` ?: 0) + stash
            stash = 0
            if (singlePlaseSum > 9) {
                stash++
                singlePlaseSum -= 10
            }
            // do list
            val tmpNode = ListNode(singlePlaseSum)
            if (resultList == null) {
                resultList = tmpNode
                resultHead = resultList
            }
            else {
                resultHead!!.next = tmpNode
                resultHead = tmpNode
            }
            // next step
            ref1 = ref1?.next
            ref2 = ref2?.next
        }
        return resultList
    }
}