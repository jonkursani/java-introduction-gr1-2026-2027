void main() {
    String text = IO.readln("Teksti: ");

    int count = 0;

    for (int i = 0; i < text.length(); i++) {
        char letter = text.charAt(i);

        if (letter == 'a' || letter == 'A') {
            count++;
        }
    }


    IO.println("Shkronja a: " + count + " here");
}