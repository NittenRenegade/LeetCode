class TwoPointersVersion_Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {

        val temp = nums.mapIndexed { index, num -> num to index }.sortedBy { it.first }

        var lastIndex = temp.size - 1
        var firstIndex = 0
        while (firstIndex < lastIndex) {
            val tempRes = temp[firstIndex].first + temp[lastIndex].first
            when {
                tempRes == target -> return intArrayOf(temp[firstIndex].second, temp[lastIndex].second)
                tempRes < target -> firstIndex++
                else -> lastIndex--
            }
        }
        return intArrayOf() // case the target is unreachable
    }
}

fun main() {
    val nums = intArrayOf(-10, 3, 12)
    val result = Solution().twoSum(nums, 2)
    for ((index, value) in result.withIndex()) {
        print(value)
        if (index < result.size - 1)
            print(", ")
    }
}