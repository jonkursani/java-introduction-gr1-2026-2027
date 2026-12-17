void main() {
//    int number = 456;
    int number = Integer.parseInt(IO.readln("N: "));
    int sum = 0;

    while (number > 0) {
        int digit = number % 10; // 456 % 10 = 6 e merr shifren e fundit
//        sum = sum + digit;
        sum += digit;

//        number = number / 10; // 456 / 10 => 45.6 => 45
        number /= 10; // e largon shifren e fundit
    }

    IO.println("Shuma: " + sum);
}