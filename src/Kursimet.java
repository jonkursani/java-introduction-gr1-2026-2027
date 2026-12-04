// Sa muaj na duhen per me kursy per me mbrri nje shume te caktume
void main() {
    // numeruesi edhe shuma fillojne prej 0
    int months = 0;
    int saved = 0; // 100 + 100 + 100

    // Qellimi sa po dojm me kursy
    int goal = Integer.parseInt(IO.readln("Sa euro doni te kurseni? "));

    // Sa kursejme ne muaj
    int monthly = Integer.parseInt(IO.readln("Sa kurseni ne muaj? "));

    while (saved < goal) {
        months++; // 0 -> 1
        saved += monthly;
        IO.println("Muaji " + months + ": " + saved + " €"); // Muaji 1: 120 €
    }

    IO.println("Pas " + months + " muajsh keni " + saved + " €");
}