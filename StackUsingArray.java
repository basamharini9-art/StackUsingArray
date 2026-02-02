 import java.util.Scanner;

public class StackUsingArray {

    static int MAX_SIZE;
    static int[] stack;
    static int top = -1;

    // push operation
    static void push(int value) {
        if (isFull()) {
            System.out.println("Stack overflow! Cannot push.");
            return;
        }
        stack[++top] = value;
        System.out.println(value + " pushed to stack");
    }

    // pop operation
    static void pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow! Cannot pop.");
            return;
        }
        System.out.println(stack[top--] + " popped from stack");
    }

    // peek operation
    static void peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.println("Top element is: " + stack[top]);
    }

    // check if stack is empty
    static boolean isEmpty() {
        return top == -1;
    }

    // check if stack is full
    static boolean isFull() {
        return top == MAX_SIZE - 1;
    }

    // display stack elements
    static void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack elements from top to bottom:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        MAX_SIZE = sc.nextInt();
        stack = new int[MAX_SIZE];

        int choice;

        do {
            System.out.println("\n--- Stack Operations Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Check if Empty");
            System.out.println("6. Check if Full");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value to push: ");
                    int val = sc.nextInt();
                    push(val);
                    break;

                case 2:
                    pop();
                    break;

                case 3:
                    peek();
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println(isEmpty() ? "Stack is empty." : "Stack is not empty.");
                    break;

                case 6:
                    System.out.println(isFull() ? "Stack is full." : "Stack is not full.");
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}

		
			
 
		