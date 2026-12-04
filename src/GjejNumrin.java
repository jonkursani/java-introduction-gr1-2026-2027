/*
*   Roboti (Kompjuteri) e gjeneron nje numer random
*   na duhet me hamendesu ose me qellu cilin numer e ka gjeneru kompjuteri
*
* */
void main() {
    int secret = (int) (Math.random() * 100) + 1; // 37; // Random

    int tries = 0; // tentimet me sa tentime e ka gjet vleren secret
    int guess = 0; // numri qe lexohet prej user-it

    IO.println("Roboti gjeneroi nje numer prej 1 - 100 cili eshte ai?");

    do {
        guess = Integer.parseInt(IO.readln("Shkruaj nje numer: "));
        tries++;

        if (guess < secret) {
            IO.println("Shkruaj nje numer me te madh!");
        } else if (guess > secret) {
            IO.println("Shkruaj nje number me te vogel!");
        }
    } while (guess != secret); // perderisa nuk e ka qellu numrin secret na kemi me iteru

    IO.println("Bravo! E gjete me " + tries + " tentime.");
}