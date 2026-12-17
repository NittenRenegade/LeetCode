class ReverseAlignment_SolutionSolution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        if (l1 == null || l2 == null)
            return  null
        // Go through the both lists, find out which is shorter, or they are equal. Count the length of the longer one.
        var pointer1 = l1
        var pointer2 = l2
        var backLinkList1: BackLinkList? = null
        var backLinkList2: BackLinkList? = null
        var counter: Byte = 0
        while (pointer1 != null && pointer2 != null) {
            if (pointer1 != null) {
                val tmpDoubleList1 = BackLinkList(pointer1)
                if (backLinkList1 != null)
                    tmpDoubleList1.prev = backLinkList1
                backLinkList1 = tmpDoubleList1
                pointer1 = pointer1.next
            }
            if (pointer2 != null) {
                val tmpDoubleList2 = BackLinkList(pointer2)
                if (backLinkList2 != null)
                    tmpDoubleList2.prev = backLinkList2
                backLinkList2 = tmpDoubleList2
                pointer2 = pointer2.next
            }
            counter++
        }

        var resultList: ListNode? = null
        var stash: Byte = 0
        // Backtrack, making -1 each step, until the shorter lists ends and the stash is empty
        // Stash get +1 each overflow and -1 the next step toward the head of the list.
        do {
            val tmpResultList: ListNode
            val tmpSum: Int = (backLinkList1?.`val` ?: 0) + (backLinkList2?.`val` ?: 0) + stash
            stash = 0
            if (tmpSum > 9) {
                stash++
                tmpResultList = ListNode(tmpSum - 10)
            } else {
                tmpResultList = ListNode(tmpSum)
            }
            if (resultList != null)
                tmpResultList.next = resultList
            resultList = tmpResultList
            backLinkList1 = backLinkList1?.prev
            backLinkList2 = backLinkList2?.prev
        } while (backLinkList1 != null || backLinkList2 != null || stash > 0)
        // Don't forget to sum.
        return  resultList
    }
}

class BackLinkList(node: ListNode) {
    val `val`: Int = node.`val`
    var prev: BackLinkList? = null
}