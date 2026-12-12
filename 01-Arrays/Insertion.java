Array Insertion in Java

1. Problem Statement

Insert a new element at a specific position in an array.

2. Approach

- Create an array with some elements.
- Specify the position where the new element should be inserted.
- Shift all elements from that position one step to the right.
- Insert the new element at the required position.
- Print the updated array.

3. Java Code

public class Insertion {
    public static void main(String[] args) {

        int[] arr = new int[6];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        int size = 5;
        int position = 2;
        int newElement = 25;

        // Shift elements to the right
        for (int i = size; i > position; i--) {
            arr[i] = arr[i - 1];
        }

        // Insert new element
        arr[position] = newElement;

        size++;

        // Print updated array
        System.out.println("Array after insertion:");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

4. Output

Array after insertion:
10 20 25 30 40 50

5. Complexity Analysis

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

6. Key Learning

Array insertion requires shifting existing elements to the right to create space for the new element.

Concept: Array Insertion
Language: Java
Topic: Data Structures & Algorithms
