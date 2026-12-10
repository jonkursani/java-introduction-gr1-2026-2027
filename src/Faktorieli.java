void main() {
    int n = Integer.parseInt(IO.readln("N: "));

    long product = 1;

    // 1 * 2 * 3
    for (int i = 1; i <= n; i++) {
//        product = product * i;
        product *= i;
        IO.println(i + "! = " + product);
    }

}