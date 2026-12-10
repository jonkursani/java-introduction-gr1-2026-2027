void main() {
//    int i = 1;
//
//    while (i <= 3) {
//        IO.println(i);
//        i++;
//    }

//    int i = 1;
//    for (int i = 1; i <= 3; i++) {
//        IO.println(i);
//    }

    // Numrat cift
//    for (int i = 2; i <= 10; i += 2) {
//        IO.print(i + " ");
//    }

    // Numrat cift prej numrit me te madh
//    for (int i = 10; i >= 1; i -= 2) {
//        IO.print(i + " ");
//    }

    // Shuma e numrave prej 1 .. n
//    int n = Integer.parseInt(IO.readln("N: "));
//
//    int sum = 0;
//
//    // 1 + 2 + 3 + 4 + 5
//    for (int i = 1; i <= n; i++) {
////        sum = sum + i;
//        sum += i;
//    }
//
//    IO.println("1..." + n + " = " + sum);

    // Iterimi i fjaleve dhe fjalive
//    String word = "Java";
//    String word = "Hyrje ne programim";
//
//    for (int i = 0; i < word.length(); i++) {
//        IO.println(i + ": " + word.charAt(i));
//    }

    // break
    for (int i = 1; i <= 10; i++) {
        if (i == 5) {
            break;
        }

        IO.print(i + " ");
    }

    IO.println();

    // continue
    for (int i = 1; i <= 10; i++) {
        if (i == 5) {
            continue;
        }

        IO.print(i + " ");
    }
}