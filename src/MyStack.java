public class MyStack {
    String[] data = new String[100];
    int top = -1;

    void push(String value) {
        if (top < data.length - 1) {
            data[++top] = value;
        } else {
            System.out.println("Stack overflow");
        }
    }

    String pop() {
        if (top >= 0) {
            return data[top--];
        }
        return "Stack is empty";
    }

    String peek() {
        if (top >= 0) {
            return data[top];
        }
        return "Stack is empty";
    }

    void display() {
        if (top == -1) {
            System.out.println("No transactions");
            return;
        }

        System.out.println("Transaction History:");
        for (int i = top; i >= 0; i--) {
            System.out.println(data[i]);
        }
    }
}