void main() {

    // *****
//    for (int col = 1; col <= 10; col++) {
//        IO.print("*");
//    }
//    IO.println();
//    IO.println("Fund");

    // Matrica 3x5
    // for-i i pare rreshtat
    // for-i i dyte kolonat
//    for (int row = 1; row <= 3; row++) {
//        for (int col = 1; col <= 6; col++) {
//            IO.print("*");
//        }
//        IO.println(); // kalo ne rreshtin e ri
//    }

    // Trekendeshi
    int n = 5;

    for (int row = 1; row <= n; row++) {
        for (int col = 1; col <= row; col++) {
            IO.print("*");
        }
        IO.println();
    }
}