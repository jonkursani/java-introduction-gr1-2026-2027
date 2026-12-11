void main() {
    int n = Integer.parseInt(IO.readln("Madhesia: "));

    // rreshta
    for (int row = 1; row <= n; row++) {

        // kolona
        for (int col = 1; col <= n; col++) {
            boolean isEdge = row == 1 || row == n || col == 1 || col == n;

//            if (row == 1 || row == n || col == 1 || col == n) {
            if (isEdge) {
                IO.print("*");
            } else {
                IO.print(" ");
            }
        }

        IO.println(); // kalo ne rreshtin e ri
    }
}