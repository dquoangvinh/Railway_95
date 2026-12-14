# Testing System Assignment 8 (Assignment Day 09)

| Exercise | Program | Nội dung |
|---|---|---|
| 1. Collection | `Program1` | Q1 List (a–l), Q2 Stack & Queue, Q3 Set, Q4 Set tên không trùng, Q5 TreeSet sắp xếp, Q6–7 Map |
| 2. Comparing | `Program2` | Q1 `Comparable` theo name; Q2 `Comparator` name → ngày sinh → điểm |
| 3. Generic | `Program3` | Q1 `Student<T>`, Q2 `print(T)`, Q4 `printArray(E[])`, Q5 `Employee<E>`, Q6 `MyMap<K, V>`, Q7 `Phone<K>`, Q8 `Staff<K>` (đề không có Question 3) |
| 4. Wildcard | `Program4` | Q1 `Salary<N extends Number>`, Q2 `MyNumber<N>`, Q3 `max(T, T)`, Q4 `MyMath<T>` (varargs cho tổng 2/3/4 số), Q5 `ArrayList<Object>` |

Ghi chú Question 2 (Stack & Queue): đề gợi ý dùng Stack để in từ sớm nhất tới muộn nhất, và Queue để in từ muộn nhất tới sớm nhất.
- Stack là LIFO, nên push từ người tới muộn nhất tới người sớm nhất; khi pop ra sẽ được thứ tự sớm nhất → muộn nhất.
- Queue là FIFO, nên offer theo thứ tự muộn nhất → sớm nhất; khi poll ra sẽ được đúng thứ tự đó.
