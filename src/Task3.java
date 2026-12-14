public class Task3 {
    public static void main(String[] args) {
        MyStack<String> stack = new MyStack<>();
        stack.push("first");
        stack.push("second");
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.size());
        System.out.println(stack.isEmpty());

        System.out.println(MyStack.isBalanced("(a[b]{c})"));
        System.out.println(MyStack.isBalanced("(]"));
        System.out.println(MyStack.isBalanced("(()"));
    }
}