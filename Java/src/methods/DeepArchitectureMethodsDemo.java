package methods;
import java.util.function.Consumer;

public class DeepArchitectureMethodsDemo {

    // ==========================================
    // 1. THE FINAL PARAMETER MODIFICATION TRAP
    // ==========================================
    public static void calculateAge(final int birthYear) {
        // birthYear = 2020; 
        // COMPILATION ERROR! Parameters marked as 'final' are strictly read-only.
        System.out.println("1. Final parameter value read safely: " + birthYear);
    }

    // ==========================================
    // 2. POLYMORPHIC WIDENING VS VARARGS COLLISION
    // ==========================================
    // Version A: Widening numeric promotions
    public static void track(double num) {
        System.out.println("2. Priority: Widened primitive directly to double.");
    }

    // Version B: Catch-all Varargs
    public static void track(int... nums) {
        System.out.println("2. Priority: Route skipped to Varargs handler.");
    }

    // ==========================================
    // 3. TYPE ERASURE AND THE COVETED BRIDGE METHOD
    // ==========================================
    static class Node<T> {
        public void setData(T data) {
            System.out.println("Node.setData called");
        }
    }

    static class MyIntegerNode extends Node<Integer> {
        // Under the hood, the compiler injects a hidden "Bridge Method":
        // public void setData(Object data) { setData((Integer) data); }
        // This is necessary because Node<T> erases structurally to Node<Object> at runtime!
        @Override
        public void setData(Integer data) {
            System.out.println("3. MyIntegerNode.setData executed safely: " + data);
        }
    }

    // ==========================================
    // EXECUTION ENGINE
    // ==========================================
    public static void main(String[] args) {
        
        // Test Trap 1: Final Parameter Call
        calculateAge(1995);

        // Test Trap 2: Widening vs Varargs Priority
        // Rule: Java prefers passing an 'int' to a single 'double' parameter (widening) 
        // over bundling it inside a variable argument array (varargs)!
        int score = 500;
        track(score); // Executes Version A (double num)

        // Test Trap 3: Bridge Method Runtime Invocation
        MyIntegerNode integerNode = new MyIntegerNode();
        Node genericReference = integerNode; // Raw type reference allocation
        genericReference.setData(42);        // Invokes the compiler-generated Bridge Method safely!

        // ==========================================
        // 4. METHOD REFERENCE NULL INTERCEPTION TRAP
        // ==========================================
        System.out.println("\n--- 4. METHOD REFERENCE LAZY EVALUATION ---");
        DeepArchitectureMethodsDemo printerInstance = null;

        try {
            // Assigning a method reference bound to a null instance target variable.
            // TRAP: The NullPointerException happens IMMEDIATELY at the assignment line,
            // NOT when the lambda function action is later invoked!
            Consumer<String> action = printerInstance::printMessage; 
            action.accept("Test");
        } catch (NullPointerException e) {
            System.out.println("Caught NPE: Method reference bound targeting a null instance exploded immediately!");
        }
    }

    public void printMessage(String msg) {
        System.out.println(msg);
    }
}
