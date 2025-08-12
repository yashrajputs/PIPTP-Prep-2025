class Main {
    public static int addLastDigits(int input1, int input2) {
        // Get absolute values to handle negative numbers
        input1 = Math.abs(input1);
        input2 = Math.abs(input2);
        
        // Extract last digits using modulo 10
        int lastDigit1 = input1 % 10;
        int lastDigit2 = input2 % 10;
        
        // Return sum of last digits
        return lastDigit1 + lastDigit2;
    }
}
