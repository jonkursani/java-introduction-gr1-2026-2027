/*
* Loops in Java
*
* While, do-while, for
*
* */
void main() {
    // numeruesi
    int number = 1;

    // if => nese
    // while => perderisa

//    while (number <= 6) {
//        IO.println("Hello, " + number);
////        number = number + 1;
////        number += 1;
////        number++;
//        number += 2;
//    }

    // numrat cift
//    int n = 2;
//
//    while (n <= 10) {
//        IO.println("n: " + n);
//        n += 2;
//    }

    // Numerimi mbrapsht
//    int n = 10;
//
////    while (n >= 1)
//    while (n > 0) {
//        IO.println(n);
//        n--;
//    }

    // Shuma e numrave
//    int n = Integer.parseInt(IO.readln("N: "));
//
//    int sum = 0;
//    int i = 1;
//
//    while (i <= n) {
////        sum = sum + i;
//        sum += i;
//        i++;
//    }

//    IO.println("Shuma e 1..." + n + " = " + sum);

    // numrat cift do-while
//    int n = 2;

//    int n = 2;
//
//    do {
//        IO.println(n);
//        n += 2;
//    } while (n <= 20);

    var again = "";
    // 1. trupi ekzekutohet para pyetjes
    do {
        IO.println("Përshëndetje!");
        // 2. pyetja në fund
        var typed = IO.readln("Edhe një herë? ");
        again = typed.trim().toLowerCase();
    } while (again.equals("po"));
    IO.println("Mirupafshim!");
}