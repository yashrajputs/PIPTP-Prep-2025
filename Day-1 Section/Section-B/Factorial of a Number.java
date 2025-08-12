class Main {
    public static int factorial(int input) {
        // Initialize result to 1
        int result = 1;
        
        // Multiply all numbers from 1 to input
        for (int i = 1; i <= input; i++) {
            result = result * i;
        }
        
        return result;
    }
}
