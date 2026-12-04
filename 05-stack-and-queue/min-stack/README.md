## 1. Problem Statement

Design a stack that supports the following operations in O(1) time:

- `push(val)`: Push an element onto the stack.
- `pop()`: Remove the element on the top of the stack.
- `top()`: Get the top element.
- `getMin()`: Retrieve the minimum element in the stack.

All operations must run in **O(1) time**.

### Example

**Input:**

```text
["MinStack","push","push","push","getMin","pop","top","getMin"]
[[],[-2],[0],[-3],[],[],[],[]]
```

**Output:**

```text
[null,null,null,null,-3,null,0,-2]
```

**Explanation:**

```text
push(-2)    Stack: [-2]
push(0)     Stack: [-2, 0]
push(-3)    Stack: [-2, 0, -3]

getMin()    Returns -3

pop()       Removes -3
            Stack: [-2, 0]

top()       Returns 0

getMin()    Returns -2
```
