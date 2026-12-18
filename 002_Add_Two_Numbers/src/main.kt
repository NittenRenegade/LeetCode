/*
You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order,
and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
You may assume the two numbers do not contain any leading zero, except the number 0 itself.

Example 1:
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807.

Example 2:
Input: l1 = [0], l2 = [0]
Output: [0]

Example 3:
Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]

Constraints:
    The number of nodes in each linked list is in the range [1, 100].
    0 <= Node.val <= 9
    It is guaranteed that the list represents a number that does not have leading zeros.

 /**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */
 class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {

    }
}
*/

fun main() {
    print("Enter the first number: ")
    val firstList = makeListNode(readln())
    //printListNode(firstList)
    print("Enter the second number: ")
    val secondList = makeListNode(readln())
    //printListNode(secondList)
    val resultList = Solution().addTwoNumbers(firstList, secondList)
    printListNode(resultList)
}

private fun makeListNode(digits: String): ListNode? {
    var head: ListNode? = null
    for (digit in digits) {
        val tmp = ListNode(digit.digitToInt())
        if (head == null) {
            head = tmp
        } else {
            tmp.next = head
            head = tmp
        }
    }
    return head
}

private fun printListNode(list: ListNode?) {
    if (list == null) {
        println("the list is empty")
        return
    }

    var tmp: ListNode? = list
    while (tmp != null) {
        print(tmp.`val`)
        tmp = tmp.next
    }
    println()
}