class Main {
    public static int isPrime(int input) {
        if (input < 2 || input > 5000) {
            return 1; 
        }
        for (int i = 2; i <= Math.sqrt(input); i++) {
            if (input % i == 0) {
                return 1; 
            }
        }
        return 2; 
    }
}
