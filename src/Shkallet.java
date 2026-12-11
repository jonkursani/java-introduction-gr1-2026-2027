void main() {
    int n = Integer.parseInt(IO.readln("Sa rreshta? "));

    // Rreshtat n - rreshta
    for (int row = 1; row <= n; row++) {

        // Printimin e hapesirave n - row here
        for (int space = 1; space <= n - row; space++) {
            IO.print(" ");
        }

        for (int col = 1; col <= row; col ++) {
            IO.print("*");
        }

        IO.println();
    }
}