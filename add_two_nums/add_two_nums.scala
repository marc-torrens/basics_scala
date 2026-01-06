/*You are given two non-empty linked lists representing two non-negative integers. 
The digits are stored in reverse order, and each of their nodes contains a single digit. 
Add the two numbers and return the sum as a linked list.*/

/**
 * Definition for singly-linked list.
 */
class ListNode(_x: Int = 0, _next: ListNode = null) {
    var next: ListNode = _next
    var x: Int = _x
    
    override def toString: String = {
        if (next == null) s"$x"
        else s"$x -> ${next.toString}"
    }
    
    def toArray: Array[Int] = {
        var result = scala.collection.mutable.ListBuffer[Int]()
        var current: ListNode = this
        while (current != null) {
            result += current.x
            current = current.next
        }
        result.toArray
    }
}

object Solution {
    def addTwoNumbers(l1: ListNode, l2: ListNode): ListNode = {
        val dummyHead = new ListNode(0)
        var current = dummyHead
        var carry = 0
        var p1 = l1
        var p2 = l2
        
        while (p1 != null || p2 != null || carry != 0) {
            val val1 = if (p1 != null) p1.x else 0
            val val2 = if (p2 != null) p2.x else 0
            val sum = val1 + val2 + carry
            
            carry = sum / 10
            current.next = new ListNode(sum % 10)
            current = current.next
            
            if (p1 != null) p1 = p1.next
            if (p2 != null) p2 = p2.next
        }
        
        dummyHead.next
    }
    
    def main(args: Array[String]): Unit = {
        // Helper function to create a linked list from an array
        def createList(arr: Array[Int]): ListNode = {
            if (arr.isEmpty) null
            else {
                val head = new ListNode(arr(0))
                var current = head
                for (i <- 1 until arr.length) {
                    current.next = new ListNode(arr(i))
                    current = current.next
                }
                head
            }
        }
        
        // Test case 1: [2,4,3] + [5,6,4] = [7,0,8]
        // Represents: 342 + 465 = 807
        val l1_1 = createList(Array(2, 4, 3))
        val l2_1 = createList(Array(5, 6, 4))
        val result1 = addTwoNumbers(l1_1, l2_1)
        println(s"Test 1:")
        println(s"  l1: [${l1_1.toArray.mkString(",")}] (represents 342)")
        println(s"  l2: [${l2_1.toArray.mkString(",")}] (represents 465)")
        println(s"  Result: [${result1.toArray.mkString(",")}] (represents 807)")
        println()
        
        // Test case 2: [0] + [0] = [0]
        val l1_2 = createList(Array(0))
        val l2_2 = createList(Array(0))
        val result2 = addTwoNumbers(l1_2, l2_2)
        println(s"Test 2:")
        println(s"  l1: [${l1_2.toArray.mkString(",")}]")
        println(s"  l2: [${l2_2.toArray.mkString(",")}]")
        println(s"  Result: [${result2.toArray.mkString(",")}]")
        println()
        
        // Test case 3: [9,9,9,9,9,9,9] + [9,9,9,9] = [8,9,9,9,0,0,0,1]
        // Represents: 9999999 + 9999 = 10009998
        val l1_3 = createList(Array(9, 9, 9, 9, 9, 9, 9))
        val l2_3 = createList(Array(9, 9, 9, 9))
        val result3 = addTwoNumbers(l1_3, l2_3)
        println(s"Test 3:")
        println(s"  l1: [${l1_3.toArray.mkString(",")}] (represents 9999999)")
        println(s"  l2: [${l2_3.toArray.mkString(",")}] (represents 9999)")
        println(s"  Result: [${result3.toArray.mkString(",")}] (represents 10009998)")
    }
}