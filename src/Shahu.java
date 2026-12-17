void main() {
    // Leximi i inputit
    int n = Integer.parseInt(IO.readln("Madhesia: "));

    // Rreshta
    for (int row = 1; row <= n; row++) {

        // Kolona
        for (int col = 1; col <= n; col++) {

            boolean isEven = (row + col) % 2 == 0;
//            if ((row + col) % 2 == 0) {
            if (isEven) {
                IO.print("#");
            } else {
                IO.print(".");
            }

        }

        // Dil ne rreshtin e ri
        IO.println();
    }
}