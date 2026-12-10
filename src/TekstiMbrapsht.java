void main() {
    String word = "Cacttus";

    // indeksi i shkronjes se fundit
    int last = word.length() - 1;

    for (int i = last; i >= 0; i--) {
        IO.print(word.charAt(i));
    }
}