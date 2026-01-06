/*Given an array of integers nums and an integer target, 
return indices of the two numbers such that they add up to target.*/

import scala.util.boundary, boundary.break

object Solution {
    def twoSum(nums: Array[Int], target: Int): Array[Int] = {
        var map = scala.collection.mutable.Map[Int, Int]()
        
        boundary:
            for (i <- nums.indices) {
                val complement = target - nums(i)
                if (map.contains(complement)) {
                    break(Array(map(complement), i))
                }
                map(nums(i)) = i
            }
            Array.empty[Int] // Should not reach here if input is valid
    }
    
    def main(args: Array[String]): Unit = {
        // Test case 1: [2,7,11,15], target = 9
        val nums1 = Array(2, 7, 11, 15)
        val target1 = 9
        val result1 = twoSum(nums1, target1)
        println(s"Input: [${nums1.mkString(",")}], target: $target1")
        println(s"Output: [${result1.mkString(",")}]")
        println(s"Values: ${nums1(result1(0))} + ${nums1(result1(1))} = ${nums1(result1(0)) + nums1(result1(1))}")
        println()
        
        // Test case 2: [3,2,4], target = 6
        val nums2 = Array(3, 2, 4)
        val target2 = 6
        val result2 = twoSum(nums2, target2)
        println(s"Input: [${nums2.mkString(",")}], target: $target2")
        println(s"Output: [${result2.mkString(",")}]")
        println(s"Values: ${nums2(result2(0))} + ${nums2(result2(1))} = ${nums2(result2(0)) + nums2(result2(1))}")
    }
}

